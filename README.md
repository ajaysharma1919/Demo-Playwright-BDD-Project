# Playwright Java BDD Automation Framework

This repository contains an end-to-end Web UI test automation framework built to validate the [Sample Demo Web Shop](https://demowebshop.tricentis.com/login) application by Tricentis. 

## 🚀 Tech Stack

| Technology | Purpose |
| :--- | :--- |
| **Java 17** | Strongly typed programming language |
| **Playwright** | Core browser automation engine |
| **Cucumber** | BDD runner and Gherkin parser |
| **TestNG** | Test execution and assertion engine |
| **Maven** | Build automation and dependency management |

## 🏗️ Framework Architecture
The framework enforces a clear separation of concerns across multiple abstraction layers:

    [ Feature Files ]  <-- Business Readable Scenarios (Gherkin)
           |
    [ Step Definitions] <-- Maps Gherkin to Java Code
           |
    [ Page Objects ]   <-- Encapsulates DOM Locators and Actions
           |
    [ Playwright ]     <-- Drives the Browser Execution
    
## 📁 Project Structure

```text
├── .github/workflows/
│   └── playwright-tests.yml     # GitHub Actions CI/CD pipeline configuration
├── src/test/java/
│   ├── factory/
│   │   └── PlaywrightFactory.java # Initializes ThreadLocal Playwright and Browser instances
│   ├── pages/
│   │   └── LoginPage.java         # Page Object class containing UI locators and methods
│   ├── runner/
│   │   └── TestRunner.java        # TestNG runner class with CucumberOptions for execution
│   └── steps/
│       ├── Hooks.java             # Cucumber Before/After hooks (handles failure screenshots)
│       └── LoginSteps.java        # Step definitions mapping Gherkin to Java/Playwright code
├── src/test/resources/
│   └── features/
│       └── login.feature          # BDD scenarios written in Gherkin syntax
├── .gitignore                     # Specifies intentionally untracked files to ignore (e.g., /target)
├── pom.xml                        # Maven configuration managing dependencies and build lifecycle
├── README.md                      # Framework documentation
└── report-screenshot.png          # Static image used for README demonstration
```

## ✨ Key Features
*   **CI/CD Integration**: Automated execution pipeline configured via GitHub Actions.
*   **Thread-Safe Execution**: Utilizes `ThreadLocal` for Playwright instance management, enabling robust parallel test execution without session leakage.
*   **Visual Failure Evidence**: Automatically captures full-page screenshots on scenario failures and embeds them into the execution report.
*   **Data-Driven Testing**: Utilizes Cucumber `Scenario Outlines` to test multiple negative data combinations efficiently.
*   **Test Categorization**: Scenarios are categorized using tags (e.g., `@smoke`, `@negative`) for targeted execution.

## ⚙️ Local Setup & Execution (New Machine)

### 1. Prerequisites
Before running this framework, ensure the following software is installed and configured on your machine:
*   **Java Development Kit (JDK) 17+**: [Download here](https://adoptium.net/) (Ensure the `JAVA_HOME` environment variable is set).
*   **Apache Maven**: [Download here](https://maven.apache.org/download.cgi) (Ensure the Maven `bin` directory is added to your system Path).
*   **Git**: [Download here](https://git-scm.com/downloads) to clone the repository.

*To verify your installations, run `java -version` and `mvn -version` in your terminal.*

### 2. Clone the Repository
Open your terminal or command prompt and execute the following commands:
```bash
git clone <YOUR_GITHUB_REPO_URL>
cd <YOUR_REPO_NAME>
```
*(Make sure to update the URL and folder name with your actual repository details).*

### 3. Install Dependencies & Browser Binaries
Playwright requires specific browser binaries (Chromium, Firefox, WebKit) to execute tests. On your very first run, these will be downloaded automatically. 

To download all Maven dependencies and compile the project, run:
```bash
mvn clean compile
```

### 4. Execute the Test Suite
To execute all test scenarios, run the following Maven command:
```bash
mvn clean test
```
*(Note: If this is the first time running the framework, the test execution might take a few extra moments as Playwright finishes downloading the required browser drivers in the background).*

---

## 📊 Test Execution Reports

This framework utilizes Cucumber's native reporting engine to generate comprehensive, easily readable HTML dashboards. 

### How to View the Report
1. Execute the test suite using the `mvn clean test` command.
2. Once the execution completes, navigate to the `target/` directory generated in the root of the project.
3. Locate the file named `cucumber-reports.html`.
4. Right-click the file, select **Open In**, and choose your preferred Web Browser (Chrome, Edge, Firefox, etc.).

*Note: If any test scenario fails, the framework automatically captures a full-page screenshot of the browser state at the moment of failure and embeds it directly into this HTML report for fast debugging.*

### Sample Report
![Cucumber Execution Report](C:\Users\Hp\eclipse-workspace\playwright-bdd-framework\report-screenshot.jpeg)