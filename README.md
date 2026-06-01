# Selenium Java Page Object Model (POM) Automation Framework

Welcome to your new enterprise-ready **Selenium Java Test Automation Framework**! This project is designed with the industry-standard **Page Object Model (POM)** pattern, engineered to be scalable, clean, thread-safe for parallel execution, and fully prepared for Continuous Integration and Continuous Deployment (CI/CD).

---

## 🚀 Key Features

*   **Programming Language**: Java 21 (LTS) for maximum performance and modern language features.
*   **Build Tool**: Maven to manage dependencies, compiler plugins, and execution.
*   **Testing Library**: TestNG for robust suite configurations, assertions, parallel execution, and lifecycle management.
*   **Design Pattern**: Page Object Model (POM) separating page-specific logic from test assertions.
*   **Thread Safety**: ThreadLocal `WebDriver` instantiation (`DriverManager`) to support reliable parallel execution.
*   **Beautiful Reporting**: Allure Reports with detailed visual dashboards, step logs, severity tags, and stories.
*   **CI/CD Prepared**: Out-of-the-box `Jenkinsfile` and `.gitignore` setup for automation.

---

## 📁 Project Architecture

The directory structure is organized as follows:

```
Automation/
│
├── .gitignore                      # Git ignore file for Java/Maven/Allure
├── Jenkinsfile                     # Jenkins declarative pipeline for CI/CD
├── pom.xml                         # Maven project configuration (dependencies & plugins)
├── README.md                       # This documentation guide
│
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── automation/
    │               ├── driver/
    │               │   └── DriverManager.java     # Thread-safe WebDriver management (Parallel execution ready)
    │               │
    │               ├── pages/
    │               │   ├── BasePage.java          # Common page actions (wait, click, write, get text)
    │               │   ├── LoginPage.java         # Page Object for Login Page
    │               │   └── SecureAreaPage.java    # Page Object for post-login Secure Area
    │               │
    │               └── utils/
    │                   └── ConfigReader.java      # Reads config.properties file
    │
    └── test/
        ├── java/
        │   └── com/
        │       └── automation/
        │           └── tests/
        │               ├── BaseTest.java          # Test setup & teardown (instantiates driver, manages config)
        │               └── LoginTests.java        # Test cases for login functionality (Positive & Negative)
        │
        └── resources/
            ├── config.properties          # Global framework configurations (browser, timeouts, URLs)
            └── testng.xml                 # TestNG suite runner XML (defines tests and parameters)
```

---

## 🛠️ Prerequisites

Before executing tests, ensure your local environment is configured with:

1.  **Java Development Kit (JDK) 21**: Verify installation by running `java -version` in your terminal.
2.  **Apache Maven**: Verify installation by running `mvn -version` in your terminal.
3.  **Google Chrome** (or Mozilla Firefox / Microsoft Edge). The framework handles the corresponding browser drivers automatically using WebDriverManager.

---

## ⚡ How to Run Tests Locally

### 1. Configure the Framework
Open [src/test/resources/config.properties](file:///c:/Users/SAMPATH/OneDrive/Documents/Automation/src/test/resources/config.properties) to manage global variables:
*   `browser`: Browser type to launch (`chrome`, `firefox`, `edge`).
*   `headless`: Set to `false` to see the browser GUI pop up during execution (perfect for learning and debugging). Set to `true` to run invisibly in the background.
*   `timeout`: Default explicit wait timeout in seconds.
*   `baseUrl`: Target URL under test.

### 2. Execute Tests via Terminal
Navigate to your project root folder and execute:
```bash
mvn clean test
```
*This command cleans previous build artifacts, compiles the Java classes, and triggers the TestNG execution.*

---

## 📊 Generating Allure Reports

Allure generates beautiful, interactive HTML reports with detailed steps and execution logs.

### 1. View Report Locally (Live Web Server)
After running tests with `mvn clean test`, start an on-the-fly local web server to automatically build and open the interactive Allure report in your default browser:
```bash
mvn allure:serve
```
*Note: Press `Ctrl + C` in the terminal to stop the Allure reporting server once you are done.*

### 2. Generate Static Report Files
To compile the raw results into a shareable, static HTML folder inside your `target/site/` directory:
```bash
mvn allure:report
```

---

## 🔗 CI/CD Setup with Jenkins

Your project includes a pre-configured `Jenkinsfile` for declarative pipelines. Follow these steps to hook it up:

### Step 1: Install Allure Plugin on Jenkins
1. Go to your Jenkins Dashboard -> **Manage Jenkins** -> **Plugins**.
2. Select the **Available Plugins** tab.
3. Search for **Allure Jenkins Plugin** and install it.

### Step 2: Configure Global Tools
1. Go to **Manage Jenkins** -> **Tools**.
2. Under **JDK installations**, click **Add JDK**. Set name to `JDK 21` and provide your path to JDK 21.
3. Under **Maven installations**, click **Add Maven**. Set name to `Maven 3.x` (or your preferred version) and choose *Install automatically*.
4. Under **Allure Commandline**, click **Add Allure Commandline**. Set name to `allure` (leaving the defaults for auto-installation).

### Step 3: Create a Jenkins Pipeline Job
1. From the dashboard, click **New Item**.
2. Enter a name (e.g., `Selenium-POM-Framework`), select **Pipeline**, and click **OK**.
3. Scroll to the **Pipeline** section, set definition to **Pipeline script from SCM**.
4. Set SCM to **Git** and enter your repository URL.
5. In **Script Path**, ensure it matches `Jenkinsfile`.
6. Click **Save** and click **Build Now** to execute the pipeline! Allure reports will appear automatically in the build dashboard.

---

## 🗂️ Git Version Control Setup

To host this repository on platforms like GitHub, GitLab, or Bitbucket:

1.  **Initialize Git Repository**:
    ```bash
    git init
    ```
2.  **Add all files to stage**:
    ```bash
    git add .
    ```
3.  **Commit the initial framework**:
    ```bash
    git commit -m "Initialize Selenium POM Java framework with TestNG, Allure & Jenkinsfile"
    ```
4.  **Connect and Push to Remote URL**:
    ```bash
    git branch -M main
    git remote add origin <YOUR_GITHUB_REPOSITORY_URL>
    git push -u origin main
    ```

---

## 💡 Designing New Page Objects & Tests

When you are ready to script tests for your custom website, follow this flow:
1.  **Create Page Object class** under `src/main/java/com/automation/pages/` extending `BasePage`.
    *   Expose element locators as private `By` variables.
    *   Implement public action methods annotated with `@Step` from Allure for readable steps.
2.  **Create Test class** under `src/test/java/com/automation/tests/` extending `BaseTest`.
    *   Use `@Test` annotation.
    *   Use Selenium steps using page instances and perform standard TestNG assertions.
3.  **Register class** inside `src/test/resources/testng.xml`.
