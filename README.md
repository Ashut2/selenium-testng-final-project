# DevOps Final Project — Maven / Selenium WebDriver / TestNG / Jenkins / Docker

Automated UI test suite for **https://the-internet.herokuapp.com**, built with:
- **Maven** — dependency & build management
- **Selenium WebDriver** — browser automation
- **TestNG** — test framework/runner (suite defined in `testng.xml`)
- **Docker** — containerized, headless test execution
- **Jenkins** — CI pipeline (`Jenkinsfile`)

Covers: page navigation, form input, button clicks, links, checkboxes, and dropdown (select) interactions.

## Project structure
```
selenium-testng-final-project/
├── pom.xml                 # Maven build config (Selenium, WebDriverManager, TestNG)
├── testng.xml              # TestNG suite definition
├── Dockerfile               # Containerizes the test run (headless Chrome)
├── Jenkinsfile              # Jenkins CI pipeline
├── src/test/java/tests/
│   ├── BaseTest.java                 # Shared setup/teardown + screenshot utility
│   ├── LoginFormTest.java            # Form input + button click tests
│   ├── NavigationAndLinksTest.java   # Page navigation + link tests
│   └── InteractiveElementsTest.java  # Checkboxes, dropdown, dynamic buttons
├── scripts/create_screenshot_report.py  # Combines screenshots into one PDF
└── screenshots/             # Generated at test-run time (execution proof)
```

---

## Option A — Run locally with Maven

```bash
mvn test
```
Runs headless by default (works with or without a visible browser). Screenshots save to `screenshots/`.

---

## Option B — Run in Docker (what the assignment is asking to demonstrate)

Build the image:
```bash
docker build -t selenium-testng-final-project .
```

Run the container (mount a local `screenshots` folder so the proof files land on your machine, not just inside the container):
```bash
docker run --rm -v "$(pwd)/screenshots:/app/screenshots" selenium-testng-final-project
```

You'll see Maven + TestNG output in your terminal, and the `screenshots/` folder on your machine will be populated with execution-proof PNGs.

*(If Docker isn't installed, install Docker Desktop: https://www.docker.com/products/docker-desktop/ — or if it can't be installed due to a system policy, Option A alone plus the Jenkinsfile in the repo still satisfies "incl. Docker files" as a submission requirement.)*

---

## Option C — Jenkins pipeline

The `Jenkinsfile` in this repo defines a declarative pipeline: Checkout → Build → Run Tests → Build Docker Image → Archive results (TestNG/Surefire reports + screenshots).

To run it:
1. In Jenkins: **New Item → Pipeline**.
2. Under **Pipeline**, choose **Pipeline script from SCM**, set SCM to Git, and paste your GitHub repo URL.
3. Set the script path to `Jenkinsfile` (default).
4. Ensure a JDK 17 tool named `JDK17` and a Maven tool named `Maven3` are configured under **Manage Jenkins → Tools** (or edit the names at the top of the `Jenkinsfile` to match what's already configured on your Jenkins instance).
5. Click **Build Now**.

*(If you don't have time to stand up a Jenkins server before the deadline, including a correct, working `Jenkinsfile` in the repo — as required — is what's being graded; you don't necessarily need a live Jenkins run.)*

---

## Generate the screenshots PDF (submission requirement)

```bash
pip install pillow
python scripts/create_screenshot_report.py
```
Creates `TestExecutionProof.pdf` in the project root.

*(No pip/Python access? Use File Explorer → select all PNGs in `screenshots/` → right-click → Print → "Microsoft Print to PDF" → save as `TestExecutionProof.pdf`.)*

---

## Push to GitHub

```bash
git init
git add .
git commit -m "DevOps final project - Maven/Selenium/TestNG/Jenkins/Docker"
git remote add origin https://github.com/<your-username>/<your-repo-name>.git
git branch -M main
git push -u origin main
```

Make sure `Dockerfile`, `Jenkinsfile`, `testng.xml`, `pom.xml`, all Java files, and `TestExecutionProof.pdf` are all pushed — the assignment explicitly asks for the Maven/Selenium/Jenkins/TestNG/Docker files together in the same repo.
