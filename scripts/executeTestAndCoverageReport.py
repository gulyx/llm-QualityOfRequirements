#!/usr/bin/env python3
"""
For each item in a JSON input file, runs in the given project directory:
    mvn clean test --fail-never -Dtest=<test_class> -PCoverage
    mvn -PCoverage jacoco:report

After each class:
    - the JaCoCo CSV report is moved to <out_dir>/jacoco_<test_class>.csv
    - the test counts are read from target/surefire-reports and appended
      to <out_dir>/testReport.csv, with the JaCoCo statement, line, branch, complexity and
      method coverage percentages (0-100, two decimals), summed over the JaCoCo classes
      whose name matches *<matched_pattern>*, where matched_pattern is the match of
      (hard|mid)\.problem[0-9]+ in the test class name (naming convention)
    - the status of each test method is read from target/surefire-reports and
      appended to <out_dir>/testReportDetailed.csv

Expected JSON format: a list of objects, each with a "test_class" field:
    [
        {"test_class": "foo.TestClass", ...},
        {"test_class": "bar.OtherTest", ...}
    ]

Usage:
    python executeTestAndCoverageReport.py input.json -o /path/to/results
    python executeTestAndCoverageReport.py input.json -o results -d /path/to/project
"""
import argparse
import csv
import glob
import json
import os
import re
import shutil
import subprocess
import sys
import xml.etree.ElementTree as ET


TEST_REPORT_HEADER = [
    "test_class", "total", "passed", "errors", "failures", "skipped",
    "statement_coverage", "line_coverage", "branch_coverage", "complexity_coverage", "method_coverage",
    "tested_classes",
]

JACOCO_COUNT_COLUMNS = [
    "INSTRUCTION_MISSED", "INSTRUCTION_COVERED",
    "LINE_MISSED", "LINE_COVERED",
    "BRANCH_MISSED", "BRANCH_COVERED",
    "COMPLEXITY_MISSED", "COMPLEXITY_COVERED",
    "METHOD_MISSED", "METHOD_COVERED",
]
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


# WARNING: JaCoCo coverage is aggregated BY NAMING CONVENTION. The class under test is
# identified by the package pattern (hard|mid)\.problem<N> found in the test class name,
# and the counters of all JaCoCo classes whose fully qualified name contains that
# pattern (i.e. matches *<pattern>*) are summed. If the convention does not match the
# production classes, the coverage cells are left empty.
PROBLEM_PATTERN = re.compile(r"(hard|mid)\.problem[0-9]+")


def match_pattern(test_class):
    """Return the matched problem pattern (e.g. 'hard.problem1312'), or None if no match."""
    match = PROBLEM_PATTERN.search(test_class)
    return match.group(0) if match else None


def read_jacoco_totals(csv_path, matched_pattern):
    """
    Sum the JaCoCo counters of the classes whose fully qualified name contains
    matched_pattern (i.e. matches *<matched_pattern>*).
    Returns a dict with the counters, or None if the report does not exist.
    """
    if not os.path.isfile(csv_path):
        return None

    totals = {column: 0 for column in JACOCO_COUNT_COLUMNS}
    with open(csv_path, newline="", encoding="utf-8") as f:
        for row in csv.DictReader(f):
            class_name = f"{row['PACKAGE']}.{row['CLASS']}"
            if matched_pattern not in class_name:
                continue
            for column in JACOCO_COUNT_COLUMNS:
                totals[column] += int(row[column] or 0)

    return totals


def coverage_percentage(covered, missed):
    """Return covered / (covered + missed) * 100 with two decimals, or '' if no items."""
    total = covered + missed
    if total == 0:
        return ""
    return f"{100.0 * covered / total:.2f}"


def jacoco_coverage_cells(csv_path, matched_pattern):
    """
    Return [statement_coverage, line_coverage, branch_coverage, complexity_coverage,
    method_coverage] as percentages, or five empty cells if the JaCoCo CSV report
    does not exist. The statement coverage is computed from the JaCoCo instruction counters.
    """
    # WARNING: convention-based aggregation (see match_pattern)
    if matched_pattern is None:
        print("WARNING: no 'hard|mid.problem<N>' pattern in the test class name, coverage left empty")
        return ["", "", "", "", ""]

    totals = read_jacoco_totals(csv_path, matched_pattern)
    if totals is None:
        return ["", "", "", "", ""]

    return [
        coverage_percentage(totals["INSTRUCTION_COVERED"], totals["INSTRUCTION_MISSED"]),
        coverage_percentage(totals["LINE_COVERED"], totals["LINE_MISSED"]),
        coverage_percentage(totals["BRANCH_COVERED"], totals["BRANCH_MISSED"]),
        coverage_percentage(totals["COMPLEXITY_COVERED"], totals["COMPLEXITY_MISSED"]),
        coverage_percentage(totals["METHOD_COVERED"], totals["METHOD_MISSED"]),
    ]


def matched_class_names(csv_path, matched_pattern):
    """
    Return the fully qualified names of the JaCoCo classes that match *<matched_pattern>*,
    sorted and joined by ';'. Returns an empty string if there is no match or no report.
    """
    # WARNING: the classes listed are those summed by read_jacoco_totals (naming convention)
    if matched_pattern is None or not os.path.isfile(csv_path):
        return ""

    names = set()
    with open(csv_path, newline="", encoding="utf-8") as f:
        for row in csv.DictReader(f):
            class_name = f"{row['PACKAGE']}.{row['CLASS']}"
            if matched_pattern in class_name:
                names.add(class_name)

    return ";".join(sorted(names))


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

        # JaCoCo coverage percentages of this class, read before the CSV report is moved
        # WARNING: the classes summed are those matching *<matched_pattern>* (naming convention)
        matched_pattern = match_pattern(test_class)
        coverage = jacoco_coverage_cells(jacoco_csv_src, matched_pattern)
        tested_classes = matched_class_names(jacoco_csv_src, matched_pattern)

        # Test counts from the Surefire reports of this class
        counts = read_surefire_counts(project_dir)
        if counts is None:
            print("Surefire reports not found")
            row = [test_class, "", "", "", "", "", *coverage, tested_classes]
        else:
            passed = counts["total"] - counts["errors"] - counts["failures"] - counts["skipped"]
            row = [test_class, counts["total"], passed,
                   counts["errors"], counts["failures"], counts["skipped"], *coverage, tested_classes]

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
