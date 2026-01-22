# HomeWork 3 - Test Automation Refactoring

## Project Refactoring Summary

This project is a refactored version of [HomeWork2-testing](https://github.com/LuKaKhanikashvili/HomeWork2-testing) with the following enhancements:

### ✅ Refactoring Completed

#### 1. **Page Object Model (POM) Pattern**
- **FormPage.java** - Encapsulates all form elements and operations
  - `fillFirstName()`, `fillLastName()`, `fillEmail()`
  - `selectGenderMale()`, `fillMobile()`
  - `selectDateOfBirth()` with month, year, day parameters
  - `selectSubject()`, `selectHobbySports()`
  - `fillCurrentAddress()`, `selectState()`, `selectCity()`
  - `submitForm()`, `getModalContent()`

- **AlertPage.java** - Encapsulates all alert-related operations
  - `navigateToAlertsPage()`
  - `clickAlertWithTextboxTab()`, `clickAlertButton()`
  - `handlePromptAlert()`, `getResultText()`
  - `testAlertWithTextbox()` - Complete workflow method

- **BaseTest.java** - Base class for all tests
  - `setUp()` - WebDriver initialization with ChromeOptions
  - `tearDown()` - Clean WebDriver resources

#### 2. **Allure Reporting Integration**

**pom.xml Dependencies:**
```xml
<dependency>
    <groupId>io.qameta.allure</groupId>
    <artifactId>allure-testng</artifactId>
    <version>2.25.0</version>
</dependency>
```

**Allure Annotations Used:**
- `@Epic("...")` - High-level feature grouping
- `@Feature("...")` - Feature categorization
- `@Story("...")` - User story description
- `@Severity(SeverityLevel.CRITICAL/HIGH/MEDIUM)` - Test importance
- `@Description("...")` - Detailed test description
- `@Step("...")` - Step-by-step test execution tracking
- `@TmsLink("...")` - Test management system links

#### 3. **Test Cases Created**

**FormTests.java (3 test methods):**
1. `testFormSubmission()` - CRITICAL - Main form submission test
2. `testFormSubmissionAlternative()` - HIGH - Alternative data test
3. Uses POM for form interaction

**AlertTests.java (3 test methods):**
1. `testAlertWithTextbox()` - CRITICAL - Basic alert handling
2. `testAlertWithTextboxAlternative()` - HIGH - Alternative input
3. `testAlertWithSpecialCharacters()` - MEDIUM - Special characters test

### Project Structure

```
homework3/
├── pom.xml
├── testng.xml
├── README.md
├── REFACTORING.md
├── .gitignore
└── src/test/java/
    ├── base/
    │   └── BaseTest.java
    ├── pages/
    │   ├── FormPage.java
    │   └── AlertPage.java
    └── tests/
        ├── FormTests.java
        └── AlertTests.java
```

### Build & Execution

**Build project:**
```bash
mvn clean compile
```

**Run tests:**
```bash
mvn clean test
```

**Generate Allure Report:**
```bash
mvn allure:report
```

**View Allure Report:**
```bash
mvn allure:serve
```

### Key Improvements Over Original

| Aspect | Original | Refactored |
|--------|----------|-----------|
| Structure | All code in test classes | Separate POM classes |
| Reusability | Code duplication | Reusable page objects |
| Maintainability | Hard to maintain | Clear separation of concerns |
| Reporting | Basic TestNG | Comprehensive Allure |
| Documentation | Minimal | Detailed annotations |
| Test organization | Flat structure | Organized by feature |
| Element management | Scattered locators | Centralized in page objects |

### Allure Report Features

The Allure report includes:
- ✅ Epic/Feature/Story hierarchy
- ✅ Severity levels for each test
- ✅ Detailed test descriptions
- ✅ Step-by-step execution logs
- ✅ Test execution timeline
- ✅ Pass/Fail statistics
- ✅ TMS links for traceability

### Technologies Used

- **Java 17**
- **Selenium WebDriver 4.16.1**
- **TestNG 7.8.0**
- **Allure 2.25.0**
- **Maven 3.x**
- **AspectJ 1.9.20**

### Author Notes

This refactoring demonstrates:
- Industry-standard POM pattern
- Professional test organization
- Comprehensive reporting capabilities
- Best practices in test automation
- Maintainable and scalable test framework

---

**Original Project:** https://github.com/LuKaKhanikashvili/HomeWork2-testing
**Refactored Project:** https://github.com/LuKaKhanikashvili/HomeWork3

Created: January 22, 2026
