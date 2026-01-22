# TestNG Selenium POM Framework with Allure Reporting

A refactored test automation framework using Page Object Model (POM) pattern with comprehensive Allure Reporting.

## Project Structure

```
src/
├── test/
│   ├── java/
│   │   ├── base/
│   │   │   └── BaseTest.java          # Base test class with WebDriver initialization
│   │   ├── pages/
│   │   │   ├── FormPage.java          # POM for DemoQA Form
│   │   │   └── AlertPage.java         # POM for Alert Testing
│   │   └── tests/
│   │       ├── FormTests.java         # Form test cases
│   │       └── AlertTests.java        # Alert test cases
│   └── resources/
│       └── allure.properties          # Allure configuration
├── pom.xml                            # Maven configuration with Allure
└── testng.xml                         # TestNG suite configuration
```

## Key Improvements (POM Pattern)

### 1. **Page Object Model Implementation**
- `FormPage.java` - Encapsulates all form elements and interactions
- `AlertPage.java` - Encapsulates all alert-related operations
- Clear separation between page interactions and test logic

### 2. **Allure Annotations Used**
- `@Epic` - High-level feature grouping
- `@Feature` - Feature categorization
- `@Story` - User story description
- `@Severity` - Test importance level (CRITICAL, HIGH, MEDIUM)
- `@Description` - Detailed test description
- `@Step` - Test step tracking
- `@TmsLink` - Test management system links

### 3. **Code Reusability**
- `BaseTest.java` - Handles WebDriver setup and teardown
- Page classes with helper methods
- Reduced code duplication

## Test Cases

### Form Tests (3 test cases)
1. **testFormSubmission** - Primary form submission test
2. **testFormSubmissionAlternative** - Alternative data set test
3. Validates form submission with modal verification

### Alert Tests (3 test cases)
1. **testAlertWithTextbox** - Basic prompt alert handling
2. **testAlertWithTextboxAlternative** - Alternative input test
3. **testAlertWithSpecialCharacters** - Special characters test

## Running Tests

### Run all tests:
```bash
mvn clean test
```

### Generate Allure Report:
```bash
mvn allure:report
```

### View Allure Report:
```bash
mvn allure:serve
```

## Dependencies

- **Selenium WebDriver** 4.16.1 - Web automation
- **TestNG** 7.8.0 - Test framework
- **WebDriverManager** 5.6.3 - Driver management
- **Allure TestNG** 2.25.0 - Test reporting
- **AspectJ** 1.9.20 - Aspect-oriented programming

## Features

✓ Page Object Model Pattern
✓ Allure Test Reporting
✓ Comprehensive Step Tracking
✓ Clear Test Documentation
✓ Reusable Base Classes
✓ Element Locators Encapsulation
✓ Explicit Wait Handling
✓ Selenium 4.x Compatible
✓ TestNG Framework
✓ Maven Build Support

## Author

Refactored Test Automation Framework
Based on original HomeWork2-testing project

## License

MIT
