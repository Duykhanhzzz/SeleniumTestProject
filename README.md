# Selenium + TestNG + Java Automation Project

This project is a simple automation testing portfolio for freshers/interns applying for QA, QC, or Tester roles. It demonstrates basic end-to-end UI testing using Selenium WebDriver and TestNG in Java.

## Project Goal

The purpose of this project is to showcase:
- Java automation test structure
- Selenium WebDriver usage
- TestNG test execution
- Basic QA validation scenarios on a public demo website
- Clean project setup suitable for GitHub portfolio

## Tech Stack

- Java 17
- Maven
- Selenium WebDriver
- TestNG
- Chrome browser

## Public Website Used for Testing

The tests are executed against SauceDemo:
- https://www.saucedemo.com/

This is a well-known public demo website often used for automation practice and UI testing.

## What the Tests Cover

The current test suite includes:
1. Successful login flow
2. Invalid login error handling

These examples reflect common QA testing scenarios such as:
- positive test case
- negative test case
- UI validation
- assertion-based verification

## Project Structure

```text
src/
  test/
    java/
      SampleTest.java
    resources/
      testng.xml
pom.xml
README.md
```

## Prerequisites

Before running the tests, make sure you have:
- JDK 17 installed
- Maven installed
- Google Chrome installed

## How to Run

From the project root, run:

```bash
mvn test
```

## Example Test Cases

### 1. Valid Login
- Open SauceDemo login page
- Enter valid username and password
- Click login
- Verify the user is redirected to the inventory page

### 2. Invalid Login
- Open SauceDemo login page
- Enter invalid credentials
- Click login
- Verify the error message is displayed

## Why This Project Is Useful for a QA Portfolio

This project helps demonstrate that you can:
- write automated tests in Java
- use Selenium for browser automation
- organize tests with TestNG
- validate real UI behavior
- present a GitHub project that shows practical QA automation skills

## Future Improvements

You can expand this project by adding:
- more test scenarios
- Page Object Model (POM)
- data-driven testing
- Extent Reports or Allure reports
- CI/CD integration

## Author

Designed as a beginner-friendly QA automation portfolio project.
