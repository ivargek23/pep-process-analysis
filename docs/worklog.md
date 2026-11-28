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
