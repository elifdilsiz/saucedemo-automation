# SauceDemo UI Test Automation

UI tests for [SauceDemo](https://www.saucedemo.com), a demo online shop, written with Java, Selenium and Cucumber.

## What is tested

| Feature | Scenarios |
| --- | --- |
| Login | Valid login, wrong password, locked out user |
| Products | Adding a product to the cart, removing it |
| Checkout | Completing an order, missing first name, last name or postal code |

## Tech stack

- Java 21
- Selenium WebDriver 4
- Cucumber 8 (BDD)
- JUnit Platform
- Maven

## Project structure

```
src/test
├── java
│   ├── pages     Page objects: locators and page actions
│   ├── steps     Step definitions and hooks
│   ├── runner    Test runner
│   └── utils     Browser and configuration management
└── resources
    ├── features  Gherkin scenarios
    └── config.properties
```

## Design notes

- **Page Object Model:** each page has its own class. Waiting, clicking and typing are shared in `BasePage`.
- **Explicit waits:** page actions wait for the element instead of using fixed sleeps.
- **Parallel execution:** two scenarios run at the same time. The driver is kept in a `ThreadLocal`, so each thread has its own browser.
- **Configuration:** the URL and headless mode are read from `config.properties` and can be overridden from the command line.
- **Screenshots:** when a scenario fails, a screenshot is added to the report.

## Running the tests

You need Java 21, Maven and Google Chrome.

Run all tests:

```
mvn test
```

Run without opening a browser window:

```
mvn test -Dheadless=true
```

Run only the scenarios with a tag (`@smoke` or `@negative`):

```
mvn test -Dcucumber.filter.tags=@smoke
```

The HTML report is created at `target/cucumber-report.html`.
