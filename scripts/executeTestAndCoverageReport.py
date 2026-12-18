#!/usr/bin/env python3
"""
For each item in a JSON input file, runs in the given project directory:
    mvn clean test --fail-never -Dtest=<test_class> -PCoverage
    mvn -PCoverage jacoco:report

After each class:
    - the JaCoCo CSV report is moved to <out_dir>/jacoco_<test_class>.csv
    - the test counts are read from target/surefire-reports and appended
      to <out_dir>/testReport.csv
    - the status of each test method is read from target/surefire-reports and
      appended to <out_dir>/testReportDetailed.csv

Expected JSON format: a list of objects, each with a "test_class" field:
    [
        {"test_class": "foo.TestClass", ...},
        {"test_class": "bar.OtherTest", ...}
    ]

Usage:
    python executeTestAndReport.py input.json -o /path/to/results
    python executeTestAndReport.py input.json -o results -d /path/to/project
"""
import argparse
import csv
import glob
import json
import os
import shutil
import subprocess
import sys
import xml.etree.ElementTree as ET


TEST_REPORT_HEADER = ["test_class", "total", "passed", "errors", "failures", "skipped"]
DETAILED_REPORT_HEADER = ["test_class", "test_method", "status"]


def load_test_classes(json_path):
    with open(json_path, encoding="utf-8") as f:
        data = json.load(f)

    if not isinstance(data, list):
        raise ValueError("The JSON file must contain a list of items")

    test_classes = []
    for i, item in enumerate(data):
        value = item.get("test_class") if isinstance(item, dict) else None

        if not isinstance(value, str) or not value.strip():
            raise ValueError(f"Item {i}: missing or invalid 'test_class' field")

        test_classes.append(value.strip())

    return test_classes


def run(cmd, cwd):
    print("$ " + " ".join(cmd))
    return subprocess.run(cmd, cwd=cwd).returncode


def surefire_xml_files(project_dir):
    reports_dir = os.path.join(project_dir, "target", "surefire-reports")
    return glob.glob(os.path.join(reports_dir, "TEST-*.xml"))


def read_surefire_counts(project_dir):
    """
    Sum the test counts of all Surefire XML reports in target/surefire-reports.
    Returns a dict with total, errors, failures, skipped, or None if no report exists.
    """
    xml_files = surefire_xml_files(project_dir)

    if not xml_files:
        return None

    counts = {"total": 0, "errors": 0, "failures": 0, "skipped": 0}
    for xml_file in xml_files:
        root = ET.parse(xml_file).getroot()
        for suite in root.iter("testsuite"):
            counts["total"] += int(suite.get("tests", 0))
            counts["errors"] += int(suite.get("errors", 0))
            counts["failures"] += int(suite.get("failures", 0))
            counts["skipped"] += int(suite.get("skipped", 0))

    return counts


def read_surefire_details(project_dir):
    """
    Return one [test_class, test_method, status] row per test case found in the
    Surefire XML reports. Status is one of: passed, failed, error, skipped.

    # TODO: further improvements needed in case of parametrized tests.
    # Their method names may include indices or parameters (e.g. "test[1]"),
    # so each invocation is reported as a separate row without grouping.
    """
    rows = []
    for xml_file in surefire_xml_files(project_dir):
        root = ET.parse(xml_file).getroot()
        for case in root.iter("testcase"):
            child_tags = {child.tag for child in case}

            if "error" in child_tags:
                status = "error"
            elif "failure" in child_tags:
                status = "failed"
            elif "skipped" in child_tags:
                status = "skipped"
            else:
                status = "passed"

            rows.append([case.get("classname", ""), case.get("name", ""), status])

    return rows


def main():
    parser = argparse.ArgumentParser(
        description="Run Maven tests per test class, generate the JaCoCo report "
                    "and save the results to the output directory."
    )
    parser.add_argument("json_file", help="JSON file with the items")
    parser.add_argument(
        "-o", "--out_dir",
        required=True,
        help="Directory where the results are saved",
    )
    parser.add_argument(
        "-d", "--dir",
        default=os.getcwd(),
        help="Maven project directory (default: current directory)",
    )
    args = parser.parse_args()

    project_dir = os.path.abspath(args.dir)
    out_dir = os.path.abspath(args.out_dir)

    if not os.path.isdir(project_dir):
        sys.exit(f"Error: directory not found: {project_dir}")

    if not os.path.isfile(os.path.join(project_dir, "pom.xml")):
        sys.exit(f"Error: pom.xml not found in {project_dir}")

    mvn = shutil.which("mvn")
    if mvn is None:
        sys.exit("Error: mvn not found in PATH")

    test_classes = load_test_classes(args.json_file)
    os.makedirs(out_dir, exist_ok=True)

    jacoco_csv_src = os.path.join(project_dir, "target", "site", "jacoco", "jacoco.csv")
    test_report_path = os.path.join(out_dir, "testReport.csv")
    detailed_report_path = os.path.join(out_dir, "testReportDetailed.csv")

    # Start new report files for this run, with their headers
    with open(test_report_path, "w", newline="", encoding="utf-8") as f:
        csv.writer(f).writerow(TEST_REPORT_HEADER)
    with open(detailed_report_path, "w", newline="", encoding="utf-8") as f:
        csv.writer(f).writerow(DETAILED_REPORT_HEADER)

    failed = []
    for test_class in test_classes:
        print(f"\n==> {test_class}")

        rc_test = run([mvn, "clean", "test", "--fail-never", f"-Dtest={test_class}", "-PCoverage"], project_dir)
        rc_report = run([mvn, "-PCoverage", "jacoco:report"], project_dir)

        # Test counts from the Surefire reports of this class
        counts = read_surefire_counts(project_dir)
        if counts is None:
            print("Surefire reports not found")
            row = [test_class, "", "", "", "", ""]
        else:
            passed = counts["total"] - counts["errors"] - counts["failures"] - counts["skipped"]
            row = [test_class, counts["total"], passed,
                   counts["errors"], counts["failures"], counts["skipped"]]

        with open(test_report_path, "a", newline="", encoding="utf-8") as f:
            csv.writer(f).writerow(row)

        # Status of each test method of this class
        details = read_surefire_details(project_dir)
        with open(detailed_report_path, "a", newline="", encoding="utf-8") as f:
            csv.writer(f).writerows(details)

        # JaCoCo CSV report
        if os.path.isfile(jacoco_csv_src):
            csv_dst = os.path.join(out_dir, f"jacoco_{test_class}.csv")
            if os.path.exists(csv_dst):
                os.remove(csv_dst)
            shutil.move(jacoco_csv_src, csv_dst)
            print(f"CSV report saved to: {csv_dst}")
        else:
            print("JaCoCo CSV report not found")

        if rc_test != 0 or rc_report != 0:
            failed.append(test_class)

    print("\n==> Summary")
    print(f"Test classes executed: {len(test_classes)}")
    print(f"Test classes with errors: {len(failed)}" + (f" ({', '.join(failed)})" if failed else ""))
    print(f"Test report: {test_report_path}")
    print(f"Detailed test report: {detailed_report_path}")
    print(f"Results directory: {out_dir}")

    sys.exit(1 if failed else 0)


if __name__ == "__main__":
    main()
