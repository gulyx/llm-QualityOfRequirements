#!/usr/bin/env python3
"""
Reads a testReport.csv file (columns: test_class, total, passed, errors, failures, skipped).

- Test classes with errors or failures are not analysed: a row is written to the output
  with the note "Mutation Analysis unfeasible, some test in the class failed".
- For each other test class, the class under test is identified by matching the package
  name of the test class against:
      (hard|mid)\\.problem[0-9]+
  The matched text is used as the target class pattern, and the command run in the given
  project directory is:
      mvn -PMutation -Dtest=<test_class> -DtargetClasses=*<matched_pattern>*
          -DtargetTests=<test_class> clean test org.pitest:pitest-maven:mutationCoverage

Then reads the PIT report target/pit-reports/mutations.xml and appends one row to
<out_dir>/mutationTestReport.csv with:
    mutation_score = detected / total          (in %, 0-100, two decimals)
    test_strength  = detected / covered        (in %, 0-100, two decimals)
    line_coverage  = covered / total           (in %, 0-100, two decimals)
    non_viable     = number of NON_VIABLE mutants
    notes          = outcome of the row: empty if everything went well, otherwise
                     a description of the problem

The PIT mutations CSV (target/pit-reports/mutations.csv) of each analysed class is also
copied to <out_dir>/pit_<test_class>.csv.

where total excludes NON_VIABLE mutants and covered excludes NO_COVERAGE mutants.
A percentage is left empty when its denominator is zero or when no report is found.
Rows whose errors or failures value is missing or not an integer are skipped.

Usage:
    python executeMutationAnalysis.py testReport.csv -o /path/to/results
    python executeMutationAnalysis.py testReport.csv -o results -d /path/to/project
"""
import argparse
import csv
import os
import re
import shutil
import subprocess
import sys
import xml.etree.ElementTree as ET


OUTPUT_HEADER = [
    "test_class", "mutation_score", "test_strength", "line_coverage", "non_viable", "notes",
]

FAILING_NOTE = "Mutation Analysis unfeasible, some test in the class failed"

# Matches the problem package of the test class, e.g. "hard.problem1312" or "mid.problem27"
PROBLEM_PATTERN = re.compile(r"(hard|mid)\.problem[0-9]+")


def load_test_rows(csv_path):
    """
    Return a list of (test_class, kind) in the order of the input file, where kind is:
    'run' (no errors and no failures), 'failing' (errors or failures), or
    'invalid' (errors or failures missing or not an integer).
    """
    rows = []

    with open(csv_path, newline="", encoding="utf-8") as f:
        reader = csv.DictReader(f)

        if reader.fieldnames is None or not {"test_class", "errors", "failures"} <= set(reader.fieldnames):
            raise ValueError("The CSV file must have 'test_class', 'errors' and 'failures' columns")

        for row in reader:
            test_class = (row["test_class"] or "").strip()
            if not test_class:
                continue

            try:
                errors = int(row["errors"])
                failures = int(row["failures"])
            except (TypeError, ValueError):
                rows.append((test_class, "invalid"))
                continue

            kind = "run" if errors == 0 and failures == 0 else "failing"
            rows.append((test_class, kind))

    return rows


def match_pattern(test_class):
    """Return the matched problem pattern (e.g. 'hard.problem1312'), or None if no match."""
    match = PROBLEM_PATTERN.search(test_class)
    return match.group(0) if match else None


def run(cmd, cwd):
    print("$ " + " ".join(cmd))
    return subprocess.run(cmd, cwd=cwd).returncode


def percentage(part, whole):
    if whole == 0:
        return ""
    return f"{100.0 * part / whole:.2f}"


def read_mutation_metrics(project_dir):
    """
    Read target/pit-reports/mutations.xml and return a list with:
    mutation_score, test_strength, line_coverage, non_viable.
    Returns None if the report does not exist.
    """
    xml_path = os.path.join(project_dir, "target", "pit-reports", "mutations.xml")
    if not os.path.isfile(xml_path):
        return None

    total = detected = covered = non_viable = 0

    root = ET.parse(xml_path).getroot()
    for mutation in root.iter("mutation"):
        status = mutation.get("status", "")

        if status == "NON_VIABLE":
            non_viable += 1
            continue

        total += 1
        if mutation.get("detected") == "true":
            detected += 1
        if status != "NO_COVERAGE":
            covered += 1

    return [
        percentage(detected, total),
        percentage(detected, covered),
        percentage(covered, total),
        non_viable,
    ]


def main():
    parser = argparse.ArgumentParser(
        description="Run PIT mutation analysis per test class without errors or failures."
    )
    parser.add_argument(
        "csv_file",
        help=(
            r"CSV file in the testReport.csv format. WARNING: the class under test is "
            r"identified by naming convention: the test class name must contain the package "
            r"pattern (hard|mid)\.problem[0-9]+, which is used as -DtargetClasses=*<match>*. "
            r"Test classes that do not match are skipped."
        ),
    )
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

    test_rows = load_test_rows(args.csv_file)
    os.makedirs(out_dir, exist_ok=True)

    report_path = os.path.join(out_dir, "mutationTestReport.csv")
    with open(report_path, "w", newline="", encoding="utf-8") as f:
        csv.writer(f).writerow(OUTPUT_HEADER)

    failed = []
    unmatched = []
    failing = []
    invalid = []
    analysed = 0

    for test_class, kind in test_rows:
        if kind == "invalid":
            invalid.append(test_class)
            continue

        if kind == "failing":
            print(f"\n==> {test_class}: skipped, some test in the class failed")
            failing.append(test_class)
            with open(report_path, "a", newline="", encoding="utf-8") as f:
                csv.writer(f).writerow([test_class, "", "", "", "", FAILING_NOTE])
            continue

        print(f"\n==> {test_class}")

        matched_pattern = match_pattern(test_class)
        if matched_pattern is None:
            print(f"WARNING: no 'hard|mid.problem<N>' pattern in {test_class}, skipped")
            unmatched.append(test_class)
            with open(report_path, "a", newline="", encoding="utf-8") as f:
                csv.writer(f).writerow([test_class, "", "", "", "", "no pattern match"])
            continue

        analysed += 1
        target_classes = f"*{matched_pattern}*"
        print(f"    target classes: {target_classes}")

        rc = run(
            [mvn, "-PMutation", f"-Dtest={test_class}",
             f"-DtargetClasses={target_classes}",
             f"-DtargetTests={test_class}",
             "clean", "test", "org.pitest:pitest-maven:mutationCoverage"],
            project_dir,
        )

        notes = []
        metrics = read_mutation_metrics(project_dir)
        if metrics is None:
            print("PIT mutations report not found")
            metrics = ["", "", "", ""]
            notes.append("mutations report not found")

        if rc != 0:
            print(f"WARNING: PIT failed for {test_class} (target classes {target_classes})")
            failed.append(test_class)
            notes.append(f"PIT exit code {rc}")

        with open(report_path, "a", newline="", encoding="utf-8") as f:
            csv.writer(f).writerow([test_class, *metrics, "; ".join(notes)])

        # Copy the PIT mutations CSV of this run to <out_dir>/pit_<test_class>.csv
        mutations_csv_src = os.path.join(project_dir, "target", "pit-reports", "mutations.csv")
        if os.path.isfile(mutations_csv_src):
            pit_csv_dst = os.path.join(out_dir, f"pit_{test_class}.csv")
            shutil.copyfile(mutations_csv_src, pit_csv_dst)
            print(f"PIT mutations CSV saved to: {pit_csv_dst}")
        else:
            print("PIT mutations.csv not found")

    print("\n==> Summary")
    print(f"Test classes analysed: {analysed}")
    print(f"Test classes with errors in PIT: {len(failed)}" + (f" ({', '.join(failed)})" if failed else ""))
    print(f"Test classes with failing tests (not analysed): {len(failing)}" + (f" ({', '.join(failing)})" if failing else ""))
    print(f"Test classes without pattern match: {len(unmatched)}" + (f" ({', '.join(unmatched)})" if unmatched else ""))
    print(f"Rows skipped (invalid errors/failures): {len(invalid)}" + (f" ({', '.join(invalid)})" if invalid else ""))
    print(f"Mutation report: {report_path}")
    print(f"Results directory: {out_dir}")

    sys.exit(1 if failed else 0)


if __name__ == "__main__":
    main()
