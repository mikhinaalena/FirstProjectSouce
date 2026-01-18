# UI Automation Tests for SauceDemo

## Description
This project contains automated UI tests for the [SauceDemo](https://www.saucedemo.com/) e-commerce website. The tests are built using Java, Selenium, and TestNG, following the PageObject design pattern.

## Project Structure

```
/
├── pom.xml                   # Maven project configuration, dependencies, and build settings
├── testng.xml                # TestNG suite configuration for running tests
├── src/
│   └── test/
│       └── java/
│           └── com/
│               └── saucedemo/
│                   ├── pages/          # PageObject classes that model the application's pages
│                   │   ├── LoginPage.java
│                   │   ├── ProductsPage.java
│                   │   ├── CartPage.java
│                   │   └── ...
│                   └── tests/          # Test classes that contain the test scenarios
│                       ├── BaseTest.java     # Base class for tests (WebDriver setup/teardown)
│                       └── SauceDemoTests.java # Main test scenarios
└── README.md                 # This file
```

### Key Components

*   **`pom.xml`**: Manages all project dependencies (Selenium, TestNG, WebDriverManager) and the build lifecycle.
*   **`testng.xml`**: Defines the test suite, allowing tests to be grouped and run together from a single point of entry.
*   **`src/test/java/com/saucedemo/pages`**: This directory contains the PageObject classes. Each class represents a specific page in the application (e.g., `LoginPage`). It encapsulates the locators and methods for interacting with that page's elements, separating the test logic from the UI interaction logic.
*   **`src/test/java/com/saucedemo/tests`**: This directory contains the actual test classes.
    *   `BaseTest.java`: A base class responsible for common setup and teardown logic. In this case, it handles initializing and quitting the `WebDriver` instance before and after each test method, ensuring a clean and independent test environment.
    *   `SauceDemoTests.java`: This class implements the test cases. It uses methods from the PageObject classes to simulate user actions (like logging in or adding items to a cart) and then uses TestNG's `Assert` to verify that the application behaves as expected.

## Technologies Used

*   **Java**: The core programming language.
*   **Selenium WebDriver**: For browser automation.
*   **TestNG**: As the testing framework for test management, execution, and assertions.
*   **Maven**: For dependency management and building the project.
*   **WebDriverManager**: To automatically manage the browser driver binaries (e.g., `chromedriver`).

## How to Run Tests

### Prerequisites
*   Java Development Kit (JDK) 8 or higher must be installed.
*   Apache Maven must be installed.

### Steps
1.  **Install Dependencies**:
    Open a terminal in the root directory of the project and run the following Maven command to download all the necessary dependencies defined in `pom.xml`:
    ```bash
    mvn clean install
    ```

2.  **Run Tests**:
    To execute the entire test suite as defined in `testng.xml`, run the following command from the project root:
    ```bash
    mvn test
    ```
    Maven will use the Surefire plugin to run the TestNG tests, and the results will be displayed in the terminal.
