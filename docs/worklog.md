# Worklog

## 2026-11-28: Repository setup

- Created the empty GitHub repository for the project: `pep-process-analysis`
- Cloned the repository to my local machine: `git clone https://github.com/ivargek23/pep-process-analysis.git`
- Added `LICENSE`: MIT License via Github's "Add a license" feature, using the default template provided by GitHub.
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
- _commons-codec override_: JGit brings commons-codec 1.22.1, flagged by VE-2026-119078 and CVE-2026-124077. The project does not use the affected `Blake3` class, so it was not affected, but I pinned 1.23.0 in `<dependencyManagement>` to clear the warnings. Checked with `./mvnw dependency:tree`.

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
