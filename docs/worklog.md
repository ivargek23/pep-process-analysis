# Worklog

## 2026-11-28: Repository setup

- Created the empty GitHub repository for the project: `pep-process-analysis`
- Cloned the repository to my local machine: `git clone https://github.com/ivargek23/pep-process-analysis.git`
- Added `LICENSE`: MIT License via GitHub's "Add a license" feature, using the default template provided by GitHub.
- Pulled the latest changes from the remote repository: `git pull origin main`
- Added `.gitattributes` file with following content to enforce LF line endings across different operating systems:
  `* text=auto eol=lf`
- Added `.editorconfig` file with the `UTF-8` charset and set 2-space indentation to match `google-java-format` style.
- Added `.gitignore` file covering common files and directories to ignore, for following categories: Maven, Java, IntelliJ IDEA, macOS, downloaded and generated files.
- Created a new directory for the documentation: `docs/` and added three markdown file templates: `links.md`, `worklog.md` and `report.md`.

### Decisions

- _Decision 1_: Java will be the programming language for the project because it is the toolchain I work with the most and it is suitable for the task of analyzing process data. It will be used with Maven as the build tool.
- _Decision 2_: For license, I chose the MIT because it is widely used and permissive license that has minimal restrictions on reuse, making it suitable for open-source projects. It allows others to use, modify, and distribute the code freely, while also providing a disclaimer of warranty.

### Mistakes

- _Mistake 1_: I ran `git init` in the parent folder before cloning the repository, which created a new Git repository in the parent folder, which meant I had nested Git repositories. Fixed by removing the "extra" `.git` folder and cloning again.

## 2026-11-29: Build, pinning and code quality

- Checked JDK version with `java -version` and confirmed that it is `Oracle OpenJDK 25.0.2`.
- Created a plain Java project with Maven in IntelliJ (New project > Java > Maven) inside the existing repository folder.
- Set `maven.compiler.release` to 25 in `pom.xml`.
- Added Maven wrapper to ensure that every build uses the same Maven version: `mvn wrapper:wrapper -Dmaven=3.9.11`, checked with `./mvnw -version`.
- Added maven-enforcer-plugin 3.7.0 with `requirePluginVersions`, `banDynamicVersions`, Java `[25,26)` and Maven `[3.9.11]`. The first `./mvnw verify` failed and listed 8 plugins without versions; pinned every one in `<pluginManagement>`, using the newest releases with no known vulnerabilities from [https://mvnrepository.com/](https://mvnrepository.com/).

  | Plugin                 | Version | Function                               |
  | ---------------------- | ------- | -------------------------------------- |
  | maven-clean-plugin     | 3.5.0   | deletes `target/` folder               |
  | maven-resources-plugin | 3.5.0   | copies resources into `target/`        |
  | maven-compiler-plugin  | 3.16.0  | compiles main and test code            |
  | maven-surefire-plugin  | 3.6.1   | runs unit tests                        |
  | maven-jar-plugin       | 3.5.1   | packages JAR                           |
  | maven-install-plugin   | 3.2.0   | installs JAR into the local repository |
  | maven-deploy-plugin    | 3.2.0   | deploys JAR to a remote repository     |
  | maven-site-plugin      | 3.22.0  | generates a project site               |

- Exact versions for every dependency and plugin, checked by the enforcer on every build, are this project's equivalent of a lockfile since Maven does not have a lockfile feature.
- Formatter: spotless-maven-plugin 3.12.0 with google-java-format 2.0.0 ([Google Java Style Guide](https://google.github.io/styleguide/javaguide.html)).
- Linter: `maven-checkstyle-plugin 3.6.0` with `Checkstyle 14.4.0` and `google_checks.xml`. The Checkstyle engine is pinned separately because the plugin's default version cannot parse Java 25. `violationSeverity` is `warning`, so warnings also fail the build.
- Replaced IntelliJ's default `Main.java` because build was failing for Spotless and Checkstyle due to formatting issues. Spotless issue was that there was no space after `//` in the comment, and Checkstyle issue was that there was no Javadoc for the class.
- Ran a check: `./mvnw verify` and got a BUILD SUCCESS message, which means that the project is set up correctly and all dependencies and plugins are working as expected.
- Wrote the toolchain versions into [README.md](../README.md).

### Decisions

- _No Spring Boot_: the analysis is a command-line program; a framework would only add dependencies to pin and explain.
- _JGit instead of calling `git`_: the assignment suggests to avoid external programs wherever possible, and the reviewer's container contains only the listed toolchain.
- _commons-codec override_: JGit brings commons-codec 1.22.1, flagged by CVE-2026-119078 and CVE-2026-124077. The project does not use the affected `Blake3` class, so it was not affected, but I pinned 1.23.0 in `<dependencyManagement>` to clear the warnings. Checked with `./mvnw dependency:tree`.

### Mistakes

- _SDKMAN_: I wanted to install Eclipse Temurin 25.0.2 so that my local JDK would match the `eclipse-temurin` image I plan to use for the clean-container test. I tried to install it with SDKMAN (exact versions, no sudo), but the installer needs Bash 4 and macOS ships Bash 3.2. Kept the installed Oracle OpenJDK 25.0.2 instead: both are built from the same OpenJDK 25.0.2 source, so results are the same.
- _pluginManagement_: first placed the enforcer, Spotless and Checkstyle inside `<pluginManagement>`, where plugins are only configured and never run. After getting the build errors and researching the solution, I moved them to `<plugins>`.

## 2026-11-30: Pinned snapshot

- Cloned `python/peps` (https://github.com/python/peps) with `JGit` via `PepRepositoryFetcher`.
- Chose the newest commit on the `main` branch as the snapshot using following command:
  `git -C data/peps log -1 --format='%H%n%cI%n%s' origin/main`. Got hash: `d929e607cdfded60672595f809b2ad377ab9ee26`.
  (2026-11-30T22:02:00+02:00
  PEP 809: Withdrawn (#5249))
- Hardcoded the hash into `PepRepositoryFetcher` as `PINNED_COMMIT_HASH`. All reads and history will stop at this commit, so the analysis will be reproducible and not affected by future changes to the `python/peps` repository.
- The clone goes to `data/peps` (path relative to the repository root, gitignored via `/data/`). If `data/peps/.git` already exists, the clone is only opened, so later runs do not download it again.
- Logging: JGit logs through SLF4J, so I added `slf4j-simple 2.0.18` (same version as JGit's `slf4j-api`) and use an SLF4J logger in my code too. This removed the "No SLF4J providers were found" warning.

### Mistakes

- _Absolute path_: the first version of `PepRepositoryFetcher` cloned into an absolute path on my Mac inside `src/main/java/`. That path does not exist on the reviewer's machine and is not gitignored. Changed it to `Path.of("data", "peps")`.
- _Reversed condition_: the check was the wrong way round (it tried to open the clone when it did not exist), which failed with `RepositoryNotFoundException`. Fixed by checking for `data/peps/.git`, and removed the leftover empty folder with `rm -rf data`.
- _slf4j-simple in the wrong place_: I first added it inside the Checkstyle plugin's `<dependencies>`, where only Checkstyle can see it. Moved it to the project's `<dependencies>`; checked with `./mvnw dependency:tree`.

## 2026-12-01: Reading at the pinned commit

- Added `getPinnedCommit` method: resolves `PINNED_COMMIT_HASH` in the clone with JGit's `RevWalk`. If the commit is missing, the program stops instead of computing numbers from nothing.
- Added `readPepFiles`: walks the file tree of the pinned commit with JGit's `TreeWalk` and reads every `peps/pep-NNNN.rst` / `.txt` file from Git's history, not from the working tree (equivalent of `git show <commit>:<path>`). Result: **748 PEP files**, which matches the "about 750 proposals" in the assignment. Files are kept in a `TreeMap`, so every run processes them in the same order.
- History is read only from the pinned commit backwards: `git.log().add(commit)` (equivalent of `git log <commit>`), never plain `git.log()`.
- Added Javadoc comments for `PepRepositoryFetcher` and its public methods after Checkstyle reported `MissingJavadocType` / `MissingJavadocMethod`; `./mvnw verify` → BUILD SUCCESS.
- Committed and pushed: `git commit -m "Clone python/peps and read PEP files at the pinned commit"`.
- Started Part 1: read PEP 1 at the pinned commit and drafted a first stakeholder diagram in draw.io.

### Mistakes

- _`.gitignore` overwritten_: IntelliJ's new-project wizard had replaced my `.gitignore` with its default template, which did not contain `/data/` and `/output/`. As a result `git add .` committed `data/peps` as an embedded repository pointer (`mode 160000`). Restored my `.gitignore`, removed the tracked paths with `git rm -r --cached data/peps .idea`, checked with `git check-ignore -v data/peps`, and pushed the fix.

## 2026-12-04: Stakeholder map

- Reworked the stakeholder diagram in draw.io into seven steps (idea, write draft, submit PR, editor review, discuss, decide, implement), each with the role that acts and what it does, based on PEP 1 sections "Start with an idea for Python", "Finding a sponsor", "Submitting a PEP", "Discussing a PEP" and "PEP Review & Resolution".
- Added the sponsor box with the five groups allowed to sponsor, the Typing Council, and the "holders of authority" band (core team elects the Steering Council, which can appoint PEP-Delegates).

## 2026-12-05: Part 1 report

- Finished the stakeholder map (`docs/images/stakeholders.drawio.svg`).
- Redrew the PEP workflow diagram from PEP 1 (`docs/images/statuses.drawio.svg`): same statuses and transitions, with labels, colours and Active on a separate track, because the original was hard to read.
- Read PEP 13 at the pinned commit for the Steering Council election, its powers and the core team's role.
- Wrote Part 1 of `docs/report.md`: stakeholder table, answers to the six questions from the assignment, and a table with the meaning of all nine statuses. Every claim is cited with a link to PEP 1 or PEP 13 at the pinned commit.
- Checked the text against the PEP 1 source and corrected: the PEP editors check structure, formatting and soundness, not the chance of acceptance; a core team member _offers_ to serve as PEP-Delegate and the Steering Council approves; the five groups can only _sponsor_, while anyone can be the champion; the Packaging Council has no role in deciding PEPs.
- Added every link used in the report to `docs/links.md` with its access date.
- Used an AI assistant (Claude) to review drafts; every statement was checked against the PEP 1 and PEP 13 text at the pinned commit.

### Mistakes

- _Unsupported claims_: when I started drafting the report, I wrongly said the sponsor moderates the discussion and that a sponsor needs knowledge of the Python ecosystem. Neither is in PEP 1, so I replaced them with what PEP 1 says (the sponsor guides the author through the logistics, "somewhat acting like a mentor", and can advise on the discussion venue).

## 2026-12-06

### Part 1: fixing links

- Re-read the cited passages in `pep-0001.rst` and `pep-0013.rst` at the pinned commit and checked their line numbers. Four claims pointed to `#L346-L351`, which only supports the PEP-Delegate claim. Changed the others: Typing Council recommendation to `#L352-L355`, announcement of the decision in the PEPs category to `#L412-L414`, implementation and status Final to `#L416-L418`.
- Replaced the link to `peps.python.org` for "Electing the Council" with a permalink to the pinned commit (`pep-0013.rst?plain=1#L98-L132`), because the assignment requires permalinks for files of the studied repository.
- Updated `docs/links.md` for each changed link.

### Part 2: parsing the PEP headers

**Goal:** turn the header of every PEP into a record and log every cleaning decision with a count.

**Design decisions**

- Parsing is split in steps:
  1. `PepHeaderParser` turns the header text into raw key/value pairs where key is the header name and value is the raw text of the header. The header ends at the first blank line, and an indented line continues the previous field.
  2. `FieldParsers` converts single raw values (dates, `Resolution`, authors).
  3. `PepMapper` interprets the fields and builds the `Pep` record. Reason: the raw split cannot fail on bad data, and all cleaning decisions (and their counts) live in one place.
- Optional header fields are `Optional` in the record. A missing optional header is not a defect (PEP 1 lists which headers are optional).
- `Resolution` keeps both the link and the date (`record Resolution(Optional<LocalDate> date, String url)`) because the header has two shapes: a date with a link, or a link only.
- The "missing `Resolution`" rule is split into decided and undecided PEPs, because only decided Standards Track PEPs are expected to have it.
- Authors: only names are kept, email addresses are dropped by the parser. The header is split at commas except before "Jr." or "Sr.", and a trailing comma is ignored.
- Name variants: grouped all names by surname and read every group with more than one name. Merged two pairs with an explicit alias map in `AuthorNames` and counted each merge in the log; the other seven groups are different people. Limit: this finds only variants that share a surname.
- Cleaning decisions are collected in a `CleaningLog` (rule to affected PEP numbers) and written to `output/cleaning.csv`, so report numbers come from code.
- Outcomes are computed for Standards Track only: 451 decided PEPs, 335 accepted in some form and 116 rejected (25.7 %); the 55 withdrawn are counted separately.

**Commands**

- Run `hr.algebra.Main` from IntelliJ and read the console output.
- `./mvnw spotless:apply` then `./mvnw verify` (Spotless, Checkstyle, tests).
- Spot-check of PEP 248 and 249 (run in `data/peps`): `git log --follow --format='%h %ad %s' --date=short -- peps/pep-0248.rst | tail -1` (same for `pep-0249.rst`).

**Results (pinned commit `d929e607cdfded60672595f809b2ad377ab9ee26`)**

- 748 files read, 747 PEPs parsed, 1 excluded (PEP 401, joke status).
- `Created`: 0 records with a missing or malformed date.
- `Resolution`: 131 undecided without header (expected), 227 decided without header, 167 link without a date, 0 unrecognised format.
- 371 distinct author names; 202 of them wrote exactly one PEP; the ten most frequent authors hold 309 of 1167 author slots.
- New authors per year: 12.3 on average in 2012 to 2018, 19.6 in 2019 to 2025.
- Spot-check: PEP 248 and 249 have `Created` 1996-05-08 and 1999-04-12, but both files were first committed on 2001-03-29 in one commit. So `Created` can be years earlier than the file's history.

**Mistakes and fixes**

- First run excluded 589 PEPs: the `Type` enum did not match "Standards Track" because of the space. Fixed by normalising the value before comparing. Check: parsed count went from 158 to 747.
- The `Resolution` rule counted all types, not only Standards Track. It showed up because PEP 3002 (a Process PEP) was in the examples and the total was larger than the number of Standards Track PEPs. Fixed by gating it on the type.
- A duplicate copy of the rule stayed in the code after the first fix, so numbers were logged twice (counts added up to 844 for 747 records, examples repeated). Removed the duplicate.
- `resolution` was declared inside the `if` block and was out of scope when building the record. Moved the parsing before the `if`.
- The first author count printed 0: the `Pep` record still received `List.of()` as authors, the parsed authors were never passed in. Fixed in `PepMapper`.
- `./mvnw verify` failed on Spotless (formatting) and then on Checkstyle (star imports, missing Javadoc on public types and methods). Fixed with `./mvnw spotless:apply`, explicit imports and Javadoc.
- Two copies of the documentation files (`links-1.md`, `worklog-1.md`) appeared in `docs/`. I removed them with `git rm` in the same paste as the `diff`, so I did not read the diff first, and the removal also deleted worklog lines that only existed in the old copy. Restored the lines from the old version in Git history.

**Findings**

- Only a small part of the decided Standards Track PEPs have a dated `Resolution`, so anything computed from that header covers a small and mostly recent subset. Time to decision needs another source (Git history).
- The `Created` header is hand-written and can differ from the date the PEP entered the repository.

### Checking the assignment

- Re-read the assignment against the repository. Still open: time to decision, evidence for the date the process changed, Git history quirks, counts for the author-format rules, the rest of the spot-check, Part 3, Part 4, the README, a command to run the whole analysis from the command line, and the clean-container test on Linux.

### Part 2: time to decision from the Git history

- `Resolution` dates cover too few PEPs, so I read the history of the `Status` header instead. `PepHistory` walks the commits from the pinned commit backwards with JGit (`RevWalk`, topological order, reversed) and records every commit where a PEP's `Status` value changes. Only the pinned commit is marked as start, so nothing newer is read.
- `DecisionTimes` takes, for each Standards Track PEP, the time from its first commit to the first commit that sets the deciding status. Result: 1865 status changes in total.
- Split the results at 2019-01-01 (start of the Steering Council model, see PEP 8016 and PEP 13) and printed the median per outcome for both periods.
- Printed the five largest single-commit status changes to look for bulk edits. Found `f866e774` (2026-06-15, "Mark various accepted PEPs as Final"), which changed 11 PEPs at once, including PEP 701 (checked with `git log -S"Status: Final" -- peps/pep-0701.rst` in `data/peps`).
- Old spellings in the history ("acepted", "draught", "postponed", ...) are read through an alias map in `Status` (12 changes); 22 values are still outside the nine statuses (Incomplete 20, one empty, one "April Fool!").

**Mistakes and fixes**

- I first counted Superseded PEPs as accepted. PEP 431 was Withdrawn and only later Superseded, so it was counted wrong. `outcomeOf` now takes the last deciding status from the history. Accepted went from 335 to 326, rejected from 116 to 118, withdrawn from 55 to 56; 6 Superseded PEPs have no deciding status in the history and get no outcome.
- `LOGGER.info` did not compile when a `collect(...)` call was passed directly (wrong overload, "Required type: Throwable"). Fixed by storing the result in a typed variable first.
- The rejection rates before and after 2019 and the participation percentages were first calculated by hand. Added log lines so every percentage in the report is printed by the code.

### Running from the terminal and on Linux

- Added `exec-maven-plugin` 3.8.0 so the analysis runs with `./mvnw -q compile exec:exec`; changed `main()` to `main(String[] args)`.
- Wrote the README: findings, pinned commit, toolchain, how to run, quality checks, structure.
- Clean container test: `docker run --rm -v "$(pwd)":/w -w /w eclipse-temurin:25-jdk bash -c "apt-get update -qq && apt-get install -y -qq git > /dev/null && git --version && ./mvnw -q compile exec:exec"`. The first try failed because the image has no git. The output was identical to the macOS run.
- Split `Main` into one method per analysis step and added `countBy` and `rate` helpers to remove duplicated code; checked that the output did not change.

### Parts 3 and 4

- Chose PEP 701 (f-strings, released in Python 3.12). Followed it from the PEP header (Created, Resolution, Discussions-To) to the Discourse thread, the Steering Council decision post, the CPython implementation and the 3.12 "What's New" page.
- Mistake: I first linked cpython PR #104004, which turned out to be the implementation of PEP 702. Replaced it with PR #102855 ("Initial implementation of PEP 701") and the tracking issue gh-102856, after opening both.
- A review pointed out that the first public proposal came before the PEP. Found the python-dev thread "f-strings in the grammar" (20-Sep-2021) and the 2022 Language Summit writeup, both by the main author, and added them as separate stages.
- Part 4: fixed an arithmetic error (589 - 500 is 89, not 83; the 6 Superseded PEPs without outcome were missing), marked the sponsor/editor filtering idea as a hypothesis, and stated that the data measures total time to decision, not the length of each stage.
- Added a "Formal role?" column to the stakeholder table so participants and affected groups are separated in one place.
- Checked that every link in the report is in `docs/links.md`.