# Worker Contracts REST API

A RESTful backend application built with **Java** and **Spring Boot** for managing workers, departments, and hourly contracts, featuring automated monthly income calculation based on contract history.

---

## Domain Model

The domain architecture models the relationship between workers, their assigned departments, experience levels (`WorkerLevel`), and associated hourly contracts (`HourContract`)[cite: 18]:

![Domain Model Diagram](docs/domain-model.png)

### Core Entities & Business Logic
- **Worker:** Represents an employee with `name`, `level` (`JUNIOR`, `MID_LEVEL`, `SENIOR`), and `baseSalary`[cite: 18]. Manages a collection of `HourContract` records and computes total monthly earnings via `income(year, month)` (`baseSalary + sum of contracts in the target period`)[cite: 18].
- **Department:** Represents the organizational unit (`ManyToOne` relationship with `Worker`)[cite: 18].
- **HourContract:** Represents billable hourly work (`date`, `valuePerHour`, `hours`), calculating individual contract value via `totalValue()`[cite: 18].
- **WorkerLevel:** Enumeration defining seniority tiers (`JUNIOR`, `MID_LEVEL`, `SENIOR`)[cite: 18].

---

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot (Spring Web, Spring Data JPA)
- **Database:** H2 In-Memory Database (with automatic database seeding on startup)
- **Build Tool:** Maven
- **Architecture:** Layered architecture (`controller`, `dto` using Java Records, `entities`, `repositories`, `config`)

---

## Project Structure

```text
src/main/java/com/savecontracts/Worker/
├── config/
│   └── SeedingConfig.java          # Initial database population for testing
├── controller/
│   └── WorkerController.java       # REST endpoints for worker and income queries
├── dto/
│   └── WorkerIncomeDTO.java        # Immutable Java Record for API responses
├── entities/
│   ├── Department.java
│   ├── HourContract.java
│   ├── Worker.java
│   └── WorkerLevel.java
├── repositories/
│   ├── DepartmentRepositories.java
│   └── WorkerRepositories.java
└── WorkerApplication.java          # Application entry point
