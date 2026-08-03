# ✈️ BlazeDemo - Playwright Java Automation Framework

An end-to-end (E2E) web test automation suite built for the [BlazeDemo](https://blazedemo.com/) travel booking application. This framework demonstrates modern test automation best practices using **Java**, **Playwright**, and the **Page Object Model (POM)** design pattern.

---

## 🛠️ Tech Stack & Dependencies

* **Language:** Java 17+
* **Automation Tool:** [Playwright for Java](https://playwright.dev/java/)
* **Test Runner:** TestNG / JUnit 5
* **Build Tool:** Apache Maven
* **Design Pattern:** Page Object Model (POM)

---

## ✨ Framework Features

* **Page Object Model (POM):** Clean separation between page elements/actions and test scripts.
* **Dynamic Table Parsing:** Scrapes and processes dynamic flight schedules, times (`java.time.LocalTime`), and prices.
* **Smart Sorting & Selection:** Features dynamic selection logic (e.g., selecting cheapest fare, earliest/latest departure times) using Java Streams and Comparators.
* **Robust Synchronization:** Utilizes Playwright's auto-waiting mechanisms to eliminate flaky test executions.
* **Headless & Headed Execution:** Easily configurable browser execution modes via Maven flags.

---

## 📁 Project Structure

```text
├── src
│   ├── main
│   │   └── java
│   │       └── pages
│   │           ├── BasePage.java            # Common driver/page methods
│   │           ├── HomePage.java            # Flight search / departure & destination selection
│   │           ├── FlightResultsPage.java   # Results table scraping & flight selection logic
│   │           └── PurchasePage.java        # Passenger details & booking confirmation
│   └── test
│       └── java
│           └── tests
│               ├── BaseTest.java            # Playwright browser lifecycle setup/teardown
│               └── FlightBookingTest.java   # End-to-end test scenarios
├── pom.xml                                  # Project dependencies & plugin configurations
├── .gitignore                               # Git exclusions (build artifacts, IDE configs)
└── README.md                                # Project documentation