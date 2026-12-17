# Selenium Automation Framework – Demo Web Shop

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.51.0-43B02A?logo=selenium&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9.9-C71A36?logo=apachemaven&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7.12.0-DC143C)
![Apache POI](https://img.shields.io/badge/Apache%20POI-6.0.0-1B4F9C)
![ExtentReports](https://img.shields.io/badge/ExtentReports-5.1.2-6A4C93)
![CI](https://img.shields.io/badge/CI-Jenkins-D24939?logo=jenkins&logoColor=white)

> **Repository:** [kshitij2201/Automation-project](https://github.com/kshitij2201/Automation-project)
> **Application under test:** [Demo Web Shop](https://demowebshop.tricentis.com/)

## 1. Project Title and Professional Introduction

This Java-based UI automation framework exercises selected user journeys on the [Demo Web Shop](https://demowebshop.tricentis.com/) using Selenium WebDriver, TestNG, Maven, Page Object Model (POM), Excel-backed test data, and reporting utilities, with a Jenkins Declarative Pipeline for CI execution.

## 2. Project Overview

This project automates key account workflows on the Demo Web Shop, currently including login and new-user registration scenarios. Page objects separate UI locators and actions from test orchestration, while reusable utilities provide browser, wait, configuration, Excel, timestamp, screenshot, and report support.

The framework is intended to demonstrate maintainable UI test design and a CI execution path. It is not a claim of complete functional coverage of the application.

### Business value

- **Repeatable validation:** Re-runs account workflows consistently after application changes.
- **Lower maintenance cost:** Page Object Model keeps UI interaction code organized and easier to update when a page changes.
- **Reusable test support:** Common browser, wait, configuration, and data utilities reduce duplication between tests.
- **Faster failure triage:** TestNG output, Extent HTML reporting, and failure screenshots provide evidence useful during debugging.
- **CI visibility:** Jenkins can build and run the Maven suite and publish TestNG results for review.

## 3. Key Features

| Area | Current implementation |
|---|---|
| UI automation | Selenium WebDriver and Page Object Model |
| Test framework | TestNG lifecycle annotations, test methods, and Smoke/Regression groups |
| Test data | Apache POI reads and writes `.xlsx` data |
| Configuration | Properties file for browser, application URL, and test account values |
| Browser setup | Driver selection for Chrome, Firefox, or Edge |
| Reporting | ExtentReports HTML output via a TestNG listener registered in `testng.xml` |
| Failure evidence | Listener captures a screenshot when a test fails |
| Build and test | Maven Compiler/Surefire-based build and TestNG suite execution |
| CI | Jenkins Declarative Pipeline with build, test, TestNG results publishing, and console notifications |

### Scope notes

- `CrossBrowserSuite.xml` contains Chrome, Firefox, and Edge parameters, but the current login and registration tests extend `BaseClass`, which reads the browser from the properties file rather than consuming the suite parameter. The suite definition alone therefore does **not** establish working cross-browser execution. Align the test base class with the parameterized setup before relying on that suite.
- The current Jenkinsfile's `Git Checkout` stage only echoes a message; it does not call `checkout scm`. Source checkout must be supplied by the Jenkins job or multibranch pipeline configuration, or added explicitly to the pipeline.
- The pipeline prints success/failure messages to the Jenkins console; email notifications and GitHub webhooks are not configured here.
- Some scenario failure paths print a failure message or catch a timeout without failing the TestNG test through an assertion. Treat the current result checks as demonstration coverage, not as a complete pass/fail oracle; stronger assertions are a planned improvement.

## 4. Technology Stack

| Technology | Version / purpose |
|---|---|
| Java | 21 (configured as the Jenkins JDK tool) |
| Selenium WebDriver | 4.51.0 |
| Apache Maven | 3.9.9 (configured as the Jenkins Maven tool) |
| TestNG | 7.12.0 |
| Apache POI | 6.0.0 |
| ExtentReports | 5.1.2 |
| Jenkins | Declarative Pipeline and TestNG Results Plugin integration |
| Browsers | Chrome, Firefox, and Microsoft Edge driver setup |
| Source control | Git and GitHub |

The Java dependencies are declared in `pom.xml`. The POM configures Surefire to run `testng.xml`; the Jenkins tool names (`JDK-21` and `Maven-3.9.9`) must exist in the Jenkins global tool configuration.

## 5. Application Under Test

The tests target the publicly accessible [Tricentis Demo Web Shop](https://demowebshop.tricentis.com/), a sample e-commerce application.

| Workflow | Test coverage in this repository |
|---|---|
| Login | Opens the login page, enters configured credentials, submits the form, and waits for the account link; a timeout is currently caught and logged rather than asserted |
| Registration | Reads registration fields from the Excel workbook, submits the form, checks the registration result, and writes the generated email back to the workbook on the success path |

The application is external to this repository. Availability, account state, network access, and any site-side changes can affect test outcomes. Use a dedicated test account and non-sensitive test data.

## 6. Framework Architecture

```mermaid
flowchart TD
    A[TestNG test classes] --> B[BaseClass: browser and test lifecycle]
    A --> C[Page objects: page locators and actions]
    A --> D[Utilities]
    B --> E[WebDriver]
    D --> F[Properties configuration]
    D --> G[Excel workbook via Apache POI]
    E --> H[Demo Web Shop]
    I[TestNG listener] --> J[ExtentReports HTML]
    I --> K[Failure screenshot]
    A --> I
    L[Maven Surefire] --> A
    M[Jenkins Pipeline] --> L
    N[Jenkins SCM/job configuration] --> M
```

### Execution flow

1. Jenkins obtains the repository from the SCM configuration associated with the job (the current Jenkinsfile does not perform an explicit checkout step).
2. The pipeline invokes `mvn clean compile`, followed by `mvn test`.
3. Maven Surefire launches the TestNG suite configured in `pom.xml` (`testng.xml`).
4. TestNG initializes the browser and test data, then invokes test methods and their page objects.
5. The listener writes test outcomes to `test-output/ExtentReport.html` and captures a screenshot for failed tests.
6. Jenkins publishes TestNG result XML files through the configured TestNG Results Plugin and writes the post-build status to the console.

## 7. Project Folder Structure

```text
selenium-automation-framework-demowebshop/
├── Jenkinsfile
├── pom.xml
├── testng.xml
├── smoke.xml
├── regression.xml
├── CrossBrowserSuite.xml
├── ParallelSuite.xml
├── src/
│   ├── main/java/
│   │   ├── com/demowebshop/object__repository/
│   │   │   ├── WelcomePage.java
│   │   │   ├── LoginPage.java
│   │   │   ├── LoginResultPage.java
│   │   │   ├── RegisterPage.java
│   │   │   └── RegisterResultPage.java
│   │   └── com/demoworkshoputilities/
│   │       ├── listeners/TestListener.java
│   │       └── utilities/
│   │           ├── BaseClass.java
│   │           ├── BaseTest.java
│   │           ├── WebDriverUtility.java
│   │           ├── WaitUtility.java
│   │           ├── FileUtility.java
│   │           ├── ExcelUtility.java
│   │           ├── JavaUtility.java
│   │           ├── ScreenshotUtility.java
│   │           └── ExtentReportManager.java
│   └── test/
│       ├── java/com/demowebshop/
│       │   ├── login/LoginTest.java
│       │   └── register/RegisterTest.java
│       └── resources/
│           ├── common_data/login.properties
│           └── Test_Specific_Data/Test_Specific_data.xlsx
├── failure_screenshots/    # Created/populated by screenshot capture
└── test-output/            # TestNG and ExtentReports output
```

The repository also contains TestNG suite XML files and small TestNG practice examples under `src/test/java/com/practice/`.

## 8. Design Pattern – Page Object Model

Each page object encapsulates the elements and actions associated with a page. For example, `LoginPage` initializes its elements with Selenium PageFactory and exposes login-oriented actions, while `LoginTest` coordinates the scenario and its result checks.

This separation helps keep:

- **Tests** focused on scenario steps and assertions.
- **Page objects** responsible for locating elements and expressing page actions.
- **Utilities** responsible for shared browser, wait, data, and reporting support.

When the application UI changes, update the relevant page object rather than duplicating locator changes across test methods.

## 9. Utility Classes

| Utility | Responsibility |
|---|---|
| `WebDriverUtility` | Opens and refreshes pages, maximizes the browser, reads page/window information, switches to a matching tab, and quits the driver |
| `WaitUtility` | Applies implicit wait and provides explicit waits for visibility, clickability, presence, invisibility, title, and alert conditions |
| `FileUtility` | Reads values from the configured Java properties file |
| `ExcelUtility` | Reads string cell data from and writes string values to the configured `.xlsx` workbook using Apache POI |
| `JavaUtility` | Generates a random number and a timestamp string |
| `ScreenshotUtility` | Captures the current browser screenshot into `failure_screenshots/` and returns its file path |
| `ExtentReportManager` | Creates and configures the Extent Spark HTML reporter at `test-output/ExtentReport.html` |

`BaseClass` centralizes TestNG setup/teardown and browser initialization for the current login and registration tests. `BaseTest` is also present and accepts a TestNG `browser` parameter; the current test classes do not extend it.

## 10. TestNG Configuration and Annotations

The framework uses TestNG lifecycle annotations in its base classes:

| Annotation | Role in the current setup |
|---|---|
| `@BeforeSuite`, `@BeforeTest`, `@BeforeClass` | Suite/test/class lifecycle hooks |
| `@BeforeMethod` | Loads configuration, creates the selected WebDriver, configures utilities, and opens the application |
| `@AfterMethod` | Quits the browser after the test method |
| `@AfterClass`, `@AfterTest`, `@AfterSuite` | Additional lifecycle hooks |
| `@Test(groups = ...)` | Marks scenarios and assigns Smoke and/or Regression groups |

`testng.xml` registers the Extent listener and lists the current login and registration test classes. Separate suite files are provided for Smoke, Regression, and browser-parameterized runs.

Current group assignments are:

- `LoginTest.loginTestScript`: `Smoke`, `Regression`
- `RegisterTest.newUserResgister`: `Smoke`

## 11. Data-Driven Testing with Excel

Registration data is stored in `src/test/resources/Test_Specific_Data/Test_Specific_data.xlsx`, in the `Register` sheet. `RegisterTest` reads gender, first name, last name, email components, and password from the configured row. It appends the current time to the email components to create a unique address and, after a successful registration result, writes the generated address back to the workbook.

The location is currently defined in `FrameworkConstant`; it is a repository-relative path. Run Maven from the project root so the configured file paths resolve as expected.

**Data hygiene:** Do not store production credentials or personal information in a committed workbook or properties file. Use dedicated, disposable test data and keep real secrets out of Git.

## 12. Cross-Browser Testing

The browser initialization code supports Chrome, Firefox, and Edge. The current base class selects the browser using the `browser` property in `src/test/resources/common_data/login.properties`. Change that value to select a browser for the current configuration.

`CrossBrowserSuite.xml` declares three TestNG tests with browser parameters and requests parallel execution. However, the current scenario classes extend `BaseClass`, which does not consume that parameter; they therefore use the properties-file value. The separate `BaseTest` does consume a `browser` parameter, but the current scenario classes do not extend it. Treat the suite as a configuration example until that wiring is aligned and verified. Do not assume parallel cross-browser execution is currently effective.

Install the selected browser on the machine that runs the tests. Selenium 4 uses Selenium Manager when resolving browser drivers; first-run driver setup may require network access.

## 13. TestNG Listeners and ExtentReports

`TestListener` implements TestNG's `ITestListener` and is registered in `testng.xml`. It creates an Extent test entry for each test, records pass/fail/skip outcomes, and flushes the report when the TestNG context finishes.

The HTML report is configured at:

```text
test-output/ExtentReport.html
```

The listener is registered in `testng.xml`; if another suite XML file should produce an Extent report, register the listener there as well.

## 14. Automatic Screenshot Capture

On a failed test, the listener obtains the test's `WebDriver`, captures a screenshot through `ScreenshotUtility`, and attaches the screenshot path to the Extent entry. Files are stored under:

```text
failure_screenshots/
```

The test classes currently extend `BaseClass`, which is the base type checked by the listener. If test inheritance changes, update and verify the listener integration accordingly.

## 15. Maven Setup and Execution

### Prerequisites

- JDK 21
- Maven 3.9.9
- Chrome, Firefox, or Edge installed for the chosen run
- Network access to the application and (when needed) Selenium Manager's driver downloads
- A valid test account configured for the Demo Web Shop login scenario

Confirm the local tools:

```bash
java -version
mvn -version
```

### Common commands

```bash
# Compile production sources
mvn clean compile

# Run the TestNG suite configured in pom.xml (testng.xml)
mvn test

# Clean, compile, and run tests
mvn clean test

# Build without running tests
mvn clean package -DskipTests
```

Surefire is configured in `pom.xml` to use `testng.xml`. To run `smoke.xml`, `regression.xml`, or another suite through Maven, change the configured `<suiteXmlFile>` in the POM to the desired suite and run `mvn test`; restore `testng.xml` afterward if that is the default suite. The alternate suite files are not individually bound to Maven profiles in the current POM.

## 16. Jenkins CI/CD Integration

The repository contains a Jenkins Declarative Pipeline. Configure Jenkins with:

1. JDK tool named `JDK-21` pointing to a Java 21 installation.
2. Maven tool named `Maven-3.9.9` pointing to Maven 3.9.9.
3. The **TestNG Results Plugin**, because the pipeline invokes its publisher.
4. SCM settings on the Jenkins job or multibranch pipeline that point to this GitHub repository. The current Jenkinsfile's `Git Checkout` stage is informational only and does not explicitly check out source code.
5. A compatible build agent with the required browser installed and the application reachable.

The pipeline currently runs compile and test stages and emits success/failure messages to the Jenkins console. It publishes TestNG XML results in the `post` section. It does not configure email notifications, GitHub webhooks, or Extent report artifact archiving.

### Current Jenkinsfile

```groovy
pipeline {
    agent any

    tools {
        jdk 'JDK-21'
        maven 'Maven-3.9.9'
    }

    stages {
        stage('Git Checkout') {
            steps {
                // This stage only logs; configure SCM checkout in Jenkins
                // or replace the echo with: checkout scm
                echo 'Source code checkout successful'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }
    }

    post {
        always {
            echo 'Publishing TestNG Results'
            step([$class: 'Publisher',
                  reportFilenamePattern: '**/testng-results.xml'])
        }
        success {
            echo 'Build completed successfully!'
        }
        failure {
            echo 'Build failed!'
        }
    }
}
```

The `bat` steps are Windows-agent commands. On a Linux Jenkins agent, use shell steps (`sh`) instead.

## 17. Jenkins Pipeline Explanation

The configured Jenkins job supplies the source checkout, then the pipeline compiles and tests the project. TestNG XML output is published after the stages complete, and a concise success/failure message is printed to the console.

| Stage / section | Purpose |
|---|---|
| Git Checkout | Currently prints a message; actual checkout is expected from Jenkins job/SCM configuration |
| Build | Runs `mvn clean compile` |
| Test | Runs `mvn test`, which uses the configured TestNG suite |
| `post: always` | Attempts to publish `testng-results.xml` through the TestNG Results Plugin |
| `post: success` / `post: failure` | Writes the build outcome to the Jenkins console |

## 18. How to Clone and Run

```bash
git clone https://github.com/kshitij2201/Automation-project.git
cd Automation-project
mvn clean test
```

Before running:

1. Install/configure JDK 21 and Maven 3.9.9.
2. Ensure the browser selected by the `browser` property is installed.
3. Set `applicationUrl`, `browser`, and dedicated test account credentials in `src/test/resources/common_data/login.properties`.
4. Review the test data in `src/test/resources/Test_Specific_Data/Test_Specific_data.xlsx`.
5. Run the command from the repository root.

Do not commit real passwords or sensitive data. Use a dedicated test account and manage secrets outside source control where possible.

## 19. Sample Test Execution Results

Test counts and outcomes depend on the application, configured account, browser, and environment; no fixed pass count is guaranteed.

| Result source | Location |
|---|---|
| Maven/Surefire summary | `target/surefire-reports/` |
| TestNG XML results | `target/surefire-reports/testng-results.xml` (when produced by Surefire) |
| Extent HTML report | `test-output/ExtentReport.html` (with the listener registered) |
| Failure screenshots | `failure_screenshots/` |
| Jenkins build output | Jenkins job console and published TestNG results |

**Screenshot placeholder:** Add a real report screenshot here after capturing it from an actual run.

```markdown
![ExtentReports execution summary](docs/images/extent-report-placeholder.png)
```

The path above is an example placeholder only; no screenshot asset is currently supplied by this README.

## 20. Future Enhancements

These are potential improvements, not claims about existing functionality:

- Connect the browser parameter in the cross-browser suite to the test base class and verify execution per browser.
- Make suite selection configurable through Maven profiles or a Surefire property.
- Move credentials into Jenkins credentials or environment-based configuration.
- Add explicit Java compiler source/target configuration to the Maven build.
- Add stronger assertions for login and registration outcomes and fail tests when the expected result is absent.
- Archive ExtentReports and failure screenshots as Jenkins build artifacts.
- Add additional user workflows and API-level checks where appropriate.
- Add structured logging and improve test-data isolation for repeated/parallel runs.
- Configure GitHub webhook triggers or email notifications if desired.

## 21. Skills Demonstrated

- Java test automation and Selenium WebDriver
- Page Object Model and separation of concerns
- TestNG lifecycle, groups, suites, and listeners
- Data-driven UI testing with Excel and Apache POI
- Browser setup, synchronization, and reusable utilities
- Failure diagnostics with screenshots and HTML reporting
- Maven build and test lifecycle
- Jenkins Declarative Pipeline and CI result publishing
- Git/GitHub source control practices

## 22. Author Information

**kshitij2201**
GitHub: [github.com/kshitij2201](https://github.com/kshitij2201)

---

If you find this project useful, consider starring the repository or opening an issue with suggestions.
