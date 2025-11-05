# Vodafone eShop & JSONPlaceholder API Automation Project

This repository contains automation scripts for two modules:

* **Web UI Testing of Vodafone eShop (Egypt)** using Selenium, Java, and Cucumber BDD.
* **API Testing using RestAssured** on the [JSONPlaceholder](https://jsonplaceholder.typicode.com) test API.

---

## Table of Contents

* [Overview](#overview)
* [Tech Stack](#tech-stack)
* [Structure](#structure)
* [Running Tests](#running-tests)

---

## Overview

This project demonstrates test automation using industry-standard tools and frameworks. It includes:

* **Web UI Automation** using Selenium and BDD (Cucumber) for a shopping scenario on [Vodafone eShop](https://eshop.vodafone.com.eg/en/).
* Select products, add them to the cart, and verify cart behavior.
* **API Automation** using RestAssured with scenarios around posts and comments on [JSONPlaceholder](https://jsonplaceholder.typicode.com).
* Verify GET, POST, PUT, DELETE endpoints.
* **TestNG** for test orchestration and assertions.
* **Maven** for build and dependency management.
* **Allure Reports** for clear test reporting.

---

## Tech Stack

* Java 17
* Selenium WebDriver
* Cucumber BDD
* TestNG
* RestAssured
* Maven
* Allure Reports
* Lombok

---

## Project Structure

```
/vodafone-automation
│
├── /src
│   ├── /main
│   │   └── /java
│   │       └── /vodafone
│   │           ├── /gui
│   │           │   ├── /pages
│   │           │   └── /utils
│   │           └── /resources
│   │       └── /jsonPlaceholder
│   │           ├── /client
│   │           ├── /config
│   │           └── /models
│   │       └── /utils
│   │           └── /core
│   │           └── /elements
│   │           └── /files
│   ├── /test
│       └── /java
│           ├── /vodafone
│   │           └── /gui
│   │               └── /bdd
│   │                   └── /hooks
│   │                   └── /runner
│   │                   └── /steps
│           │   └── /jsonPlaceholder
│           │       └── /api
│           │           └── /api
│           │               └── /tests
├── pom.xml
├── testng.xml
├── README.md
└── .gitignore
```

---

## Running Tests

### Prerequisites

* Java Development Kit (JDK 17) installed
* IDE (e.g., IntelliJ, Eclipse)
---

### Steps

* **Clone the repo:**

```bash
git clone https://github.com/abdulaziz-777/vodafone-automation
cd vodafone-automation
```

* **Install dependencies:**

```bash
mvn clean install
```

* **Run all tests using TestNG suite:**

```bash
mvn test -DsuiteXmlFile=testng.xml
```

* **Generate Allure reports:**

```bash
# Run after tests
allure serve target/allure-results
```