# BudgetBalancer

A simple Expense Tracking REST API built with Spring Boot — focused on clean layered architecture, structured logging, and unit-tested business logic.

## Tech Stack

Spring Boot · Spring Data JPA · MySQL · SLF4J · JUnit 5 · Mockito · Lombok · Maven

## Features

- Add, view, update, and delete expenses
- Input validation (non-blank fields, positive amounts)
- Proper HTTP status codes
- SLF4J logging across the service layer
- Unit tests on the service layer with **100% line coverage** (JUnit 5 + Mockito)

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/expenses` | Add a new expense |
| GET | `/api/expenses` | Get all expenses |
| GET | `/api/expenses/{id}` | Get expense by ID |
| PUT | `/api/expenses/{id}` | Update an expense |
| DELETE | `/api/expenses/{id}` | Delete an expense |

**Sample request:**
```json
{
    "description": "Grocery shopping",
    "amount": 1500.50,
    "category": "Food",
    "date": "2026-06-19"
}
```

## Testing

7 unit tests cover the Service layer, with the repository mocked using Mockito to isolate business logic from the database — covering all CRUD operations plus not-found edge cases.

```bash
mvn test
```

## Running Locally

1. Create the database:
```sql
CREATE DATABASE budget_balancer;
```

2. Configure `src/main/resources/application.properties` with your MySQL credentials.

3. Run:
```bash
mvn spring-boot:run
```

API runs at `http://localhost:9093/api/expenses`
