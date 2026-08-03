# Enterprise-Grade Selenium + TestNG + Java Automation Project

Welcome to my Automation Testing Portfolio. This project demonstrates high-quality, production-ready UI automation designed to showcase industry-standard methodologies suitable for **QA Automation Engineer / QA Analyst** roles.

Rather than simple, linear scripting, this framework is engineered using the **Page Object Model (POM)** design pattern, utilizing robust **Explicit Waits**, **Abstract Base Classes**, and **Fluent API helper actions**.

---

## 🎯 Project Objectives & Highlights

This repository highlights critical software engineering and QA automation competencies:
- **Page Object Model (POM):** Complete decoupling of test assertion logic from page element locators and UI interaction actions, maximizing code reusability and maintainability.
- **Robust Synchronization (Zero Flakiness):** Strict adherence to **Explicit Waits (`WebDriverWait`)** rather than unstable implicit waits or fragile `Thread.sleep()` pauses. Elements are dynamically waited for before interaction.
- **Abstract Base Layers:** Utilization of generic base wrappers (`BasePage` and `BaseTest`) to centralize driver lifecycle operations and safe Selenium actions.
- **Clean TestNG Suite Configuration:** Execution managed cleanly via an XML suite descriptor (`testng.xml`), ready for CI/CD integration.
- **Full End-to-End Business Flow:** Execution of complex, multi-page user journeys (Cart, Information, Overview, Confirmation) beyond trivial login tests.

---

## 🛠️ Tech Stack & Dependencies

- **Language:** Java 17 (Object-Oriented Programming, clean code principles)
- **Engine:** Selenium WebDriver (v4.24.0) with automated driver management
- **Test Runner:** TestNG (v7.10.0) for execution control, assertions, and reporting
- **Build Tool:** Maven (dependency management & automated test execution)
- **Target App:** [SauceDemo - Swag Labs](https://www.saucedemo.com/) (Standard public industry sandbox)

---

## 📂 Framework Directory Structure

```text
SeleniumTestProject/
│
├── src/
│   └── test/
│       ├── java/
│       │   ├── pages/                   # PAGE OBJECTS LAYER (Locators & Actions)
│       │   │   ├── BasePage.java        # Core page wrapper for explicit-wait actions
│       │   │   ├── LoginPage.java       # Locators & actions for credentials entry
│       │   │   ├── InventoryPage.java   # Locators & actions for product catalog & cart badge
│       │   │   ├── CartPage.java        # Locators & actions for cart verification
│       │   │   └── CheckoutPage.java    # Locators & actions for multi-step checkout
│       │   │
│       │   └── tests/                   # TEST SUITE LAYER (Assertions & Flow)
│       │       ├── BaseTest.java        # Setup/teardown browser lifecycle hook
│       │       ├── LoginTest.java       # Verification of positive/negative login flows
│       │       └── CheckoutTest.java    # Verification of End-to-End purchase flow
│       │
│       └── resources/
│           └── testng.xml               # Suite runner definition
│
├── pom.xml                              # Maven configuration & dependency manager
└── README.md                            # Documentation
```

---

## 🧪 Implemented Test Scenarios

### 1. Positive Login Validation (`LoginTest.java`)
*   **ID:** TC01
*   **Goal:** Ensure a valid user is correctly authenticated and navigated.
*   **Steps:** Navigate to home $\rightarrow$ Enter `standard_user` $\rightarrow$ Enter `secret_sauce` $\rightarrow$ Click Login.
*   **Assertions:** Verify redirection URL contains `/inventory.html`, page title is `"Swag Labs"`, and product list is fully visible.

### 2. Negative Login Validation (`LoginTest.java`)
*   **ID:** TC02
*   **Goal:** Ensure incorrect or locked-out credentials fail gracefully with feedback.
*   **Steps:** Navigate to home $\rightarrow$ Enter `locked_out_user` $\rightarrow$ Enter incorrect password $\rightarrow$ Click Login.
*   **Assertions:** Verify error container is visible, contains text `"Epic sadface"`, and the user remains safely on the login page.

### 3. End-to-End Purchase Flow (`CheckoutTest.java`)
*   **ID:** TC03
*   **Goal:** Verify a complete checkout funnel (from shopping catalog to successful payment).
*   **Steps:**
    1.  Log in as `standard_user`.
    2.  Add `"sauce-labs-backpack"` product to the shopping cart.
    3.  Assert shopping cart badge dynamically increments to `1`.
    4.  Navigate to Cart, verify the product name matches `"Sauce Labs Backpack"`.
    5.  Proceed to checkout, enter customer metadata (Name, Postal Code).
    6.  Complete the order from the Overview page.
*   **Assertions:** Verify that the Order Complete page is reached, and the final confirmation header text matches **`"Thank you for your order!"`**.

---

## 🚀 How To Run The Framework

### Prerequisites
Before running, make sure you have:
- **JDK 17** installed (and configured in your `JAVA_HOME` path).
- **Apache Maven** installed.
- **Google Chrome** browser installed.

### Execution Command
Open your terminal in the root folder of this project and execute:

```bash
mvn test
```

Maven will automatically download required dependencies, resolve the matching ChromeDriver version, compile the test files, and run the suite defined in `src/test/resources/testng.xml`.

---

## 💡 Key Design & Engineering Decisions

### 1. Why Explicit Waits over Implicit Waits?
Combining implicit and explicit waits is heavily discouraged in Selenium as it can cause unpredictable timeout multipliers. This framework uses **Explicit Waits (`WebDriverWait`)** encapsulated inside `BasePage`. Actions like `click` and `writeText` dynamically wait for element visibility up to 10 seconds. This avoids fragile "static sleeps" (`Thread.sleep`) and eliminates flaky test runs.

### 2. Fluent Action APIs

The LoginPage class provides a centralized login helper via the login(username, password) method. This method combines a sequence of smaller actions into a single reusable workflow, making the test code more concise, readable, and easier to maintain.

public void login(String username, String password) {
    enterUsername(username);
    enterPassword(password);
    clickLogin();
}
-------
### 3. Centralized Base Classes
- `BasePage` encapsulates recurring low-level Selenium activities (`driver.findElement`, `ExpectedConditions.visibilityOfElementLocated`). If a locator method or Selenium behavior updates in the future, it only needs to be modified in **one** place.
- `BaseTest` manages the browser environment (`ChromeOptions`). We can easily toggle head/headless mode, define resolutions (`1920x1080`), or switch browsers without touching single test cases.

---

## 👤 Author
Developed with dedication as a professional showcase of test automation, clean code architectures, and QA engineering best practices.
