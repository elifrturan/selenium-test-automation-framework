# Selenium Test Automation Framework

This repository contains a **Java-based Selenium Test Automation Framework** developed using **TestNG**.  
The project is designed to automate functional test scenarios for web applications and demonstrate core test automation concepts.

---

## 📌 Project Overview

The framework covers real-world automation scenarios such as:
- Login validation
- Product search
- Add-to-cart workflows
- Cross-browser testing
- Parameterized and grouped test execution

The project is structured to reflect **professional QA automation practices** and is actively extendable.

---

## 🧰 Technologies & Tools

- **Java**
- **Selenium WebDriver**
- **TestNG**
- **WebDriverManager**
- **Maven**
- **Git & GitHub**

---

## 🧪 Test Features

- **BaseTest architecture** for reusable setup and teardown
- **Cross-browser testing** (Chrome, Edge)
- **Data-driven testing** using TestNG `@DataProvider`
- **Test grouping** (Smoke, Regression, Integration)
- **Test dependencies** using `dependsOnMethods`
- **Parameterized test execution**
- **Window & pop-up handling**
- **Assertions** using TestNG `Assert` and `SoftAssert`

---

## ▶️ How to Run Tests

### 1️⃣ Clone the repository
```bash
git clone https://github.com/elifrturan/selenium-test-automation-framework
```
### 2️⃣ Navigate to the project directory
```bash
cd selenium-test-automation-framework
```
### 3️⃣ Run tests with Maven
```bash
mvn test
```
## 🌐 Cross-Browser Execution

Browser selection is handled via TestNG parameters.

### Example testng.xml:
```bash
<suite name="Automation Suite">
    <parameter name="browser" value="chrome"/>
    <test name="UI Tests">
        <classes>
            <class name="com.examples.tests.AmazonSearchAndAddToCartTest"/>
        </classes>
    </test>
</suite>
```
Supported browsers:
- Chrome
- Edge

## 🚀 Future Improvements

- The following enhancements are planned:
- Page Object Model (POM) implementation
- Explicit Wait strategy with WebDriverWait
- Test reporting (Allure / Extent Reports)
- Screenshot capture on test failure
- CI/CD integration (GitHub Actions)

## 👤 Author
- Elif Rümeysa TURAN
- Full-Stack Developer | QA Automation Enthusiast
- 📌 GitHub: https://github.com/elifrturan
