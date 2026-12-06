# Python Enhancement Proposal (PEP) Process Analysis

## Overview

_Who decides how Python changes?_ This project analyses the Python Enhancement Proposal (PEP) process, comparing the official documentation with the history of [python/peps](https://github.com/python/peps).

### Approach

Analysis is made by reading one fixed snapshot of the repository so that the numbers are reproducible.

> Pinned commit of `python/peps` repository: `d929e607cdfded60672595f809b2ad377ab9ee26`

The full project analysis and results can be found in: [report](docs/report.md)

**Key findings (all numbers were printed by the code):**

- The snapshot consists of **748** PEP files; 747 of those were analysed while 1 was excluded because its status is not one of the nine defined in PEP 1 (PEP 401).
- Of the Standards Track PEPs that were decided or withdrawn, 326 were accepted, 118 were rejected (26.6 % of the decided ones) and 56 were withdrawn, which is counted separately from rejection.
- Time from a PEP's first commit to the commit recording its outcome, measured before and after the 2019 governance change: median 80 days (accepted), 424 (rejected), 769 (withdrawn) before 2019, versus 130/210/526 after. These dates are approximations — for example a single bulk commit in 2026 marked 11 accepted PEPs as Final at once.
- 371 distinct author names; 202 of them wrote exactly one PEP, and the ten most frequent authors hold 309 of 1167 author slots.
- Authors writing their first PEP per year rose from 12.3 on average in 2012 to 2018 to 19.6 in 2019 to 2025, around the change to the Steering Council governance model.

## Toolchain

Everything needed to run the project. Nothing else is required.

| Tool         | Version                                                                                            | Notes                                                                                         |
| ------------ | -------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- |
| Linux        | Verified in eclipse-temurin:25-jdk (Debian 12, git via apt) — clean container, no OS-specific code | The project also runs on macOS                                                                |
| JDK          | OpenJDK 25.0.2 (any 25.x passes the build check)                                                   | `java` must be on the `PATH`                                                                  |
| Apache Maven | 3.9.11                                                                                             | Downloaded automatically by the Maven Wrapper `./mvnw`; nothing to install                    |
| git          | any                                                                                                | Only to clone this repository; the code reads `python/peps` with JGit and does not call `git` |

Libraries and plugins have exact versions in [pom.xml](pom.xml) and the build fails if any is unpinned (maven-enforcer-plugin). Important ones: JGit 7.8.1.202611041320-r, slf4j-simple 2.0.18, Spotless 3.12.0 with google-java-format 2.0.0, Checkstyle 14.4.0 with `google_checks.xml`, exec-maven-plugin 3.8.0.

The first run needs internet access: Maven Central (Maven and dependencies) and GitHub (clone of `python/peps`, under 100 MB). Nothing is installed globally, root is not needed, and everything the program downloads or generates stays inside the repository directory.

## How to run the analysis

From a fresh clone, in the repository root:

```
git clone https://github.com/ivargek23/pep-process-analysis.git
cd pep-process-analysis
./mvnw -q compile exec:exec
```

What it does:

1. Clones `python/peps` into `data/peps` (skipped if the folder already exists) and checks that the pinned commit is there.
2. Reads every PEP file and its Git history **at the pinned commit only**, never the working tree and never anything newer.
3. Prints every number used in the report to the console (log lines), and writes the cleaning log to `output/cleaning.csv`.

`data/` and `output/` are listed in `.gitignore` and are never committed. Delete the repository directory to remove everything the program created.

## Code quality checks

`./mvnw verify`

This runs the build-tool check (enforcer), the formatter check (Spotless with google-java-format), the linter (Checkstyle with Google checks, warnings fail the build) and the tests. To fix formatting automatically, run `./mvnw spotless:apply` first.

## Project structure

```
.
├── README.md                this file
├── LICENSE                  MIT License
├── pom.xml                  build, pinned dependencies, plugins, formatter and linter configuration
├── mvnw, mvnw.cmd, .mvn/    Maven Wrapper
├── .gitignore               excludes data/, output/, build output and IDE files
├── .gitattributes           enforces LF line endings
├── .editorconfig            encoding, line endings, indentation
├── docs/
│   ├── report.md            the analysis (Parts 1 to 4)
│   ├── worklog.md           step-by-step log of the work
│   ├── links.md             every external source with access date
│   └── images/              diagrams used in the report
└── src/main/java/hr/algebra/
    ├── Main.java            runs the whole analysis and prints the results
    ├── data/                records and enums (Pep, Status, Type, Resolution, Decision),
    │                        cleaning log, Git history reader, decision times
    └── utils/               clone of python/peps at the pinned commit, header parsing and cleaning
```

## Author

Ivona Vargek (ivargek23)

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
