# Test Automation Framework

Java + Selenium + TestNG + Aquality Selenium

## Framework Overview

This is a **Page Object Model (POM)** based test automation framework built using **Aquality Selenium** for UI testing.  
It provides a clean, maintainable structure with utilities for file handling, JSON parsing, test data management, and reusable components.

Project name: `java_unit_3_framework`

## Technologies Used

- **Java 17**
- **Selenium WebDriver**
- **TestNG** (test execution & reporting)
- **Aquality Selenium** (enhanced Selenium wrapper with stable element interactions)
- **Maven** (dependency management & build)
- **Lombok** (reducing boilerplate code)
- **GSON** (JSON parsing & serialization)
- **Awaitility** (fluent waiting utilities)

## Design Patterns & Principles

- **Page Object Model (POM)** – UI elements and interactions are encapsulated in dedicated page classes
- **Data-Driven Testing** – Test data is externalized in JSON files
- **Utility Classes** – Reusable helper methods marked with Lombok's `@UtilityClass`
- **Separation of Concerns** – Clear distinction between tests, pages, utilities, models, and configuration

## Project Structure
``` bash
java_unit_framework/
├── pom.xml
├── src/
│   └── test/
│       ├── java/
│       │   ├── pages/         # ← Page Objects go HERE (test code)
│       │   ├── tests/         # ← TestNG @Test classes
│       │   ├── utils/         # ← Test utilities (JSON helper, waits, etc.)
│       │   ├── models/        # ← POJOs for test data
│       │   └── constants/     # ← Test constants & enums
│       └── resources/
│           ├── settings.json
│           ├── env.json
│           ├── prod.json
│           ├── dev.json
│           └── testdata/      # ← All test data JSON files
└── README.md                # Project documentation (this file)
```




### Key Packages

| Package      | Purpose                                                                 |
|--------------|-------------------------------------------------------------------------|
| `pages`      | Page Object Model classes containing UI elements and actions            |
| `tests`      | TestNG test classes with `@Test` methods                                |
| `utils`      | Helper classes for common operations (file handling, JSON parsing, etc.)|
| `models`     | Plain Old Java Objects (POJOs) used for JSON deserialization            |
| `constants`  | Reusable constants, enums, and shared values                            |

### Configuration Files

| File               | Description                                              |
|--------------------|----------------------------------------------------------|
| `pom.xml`          | Maven dependencies (TestNG, Aquality Selenium, Lombok, etc.) |
| `settings.json`    | Global framework settings: browser type, timeouts, etc.  |
| `env.json`         | Specifies the current environment (e.g., `"env": "prod"`)|
| `prod.json` / `dev.json` | Environment-specific URLs, credentials, and settings |
| `testdata/*.json`  | External test data used for data-driven tests and assertions |

## Getting Started

1. Clone the repository
2. Ensure Java 17 and Maven are installed
3. Run tests:
   ```bash
   mvn clean test