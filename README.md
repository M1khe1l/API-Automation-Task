# API Automation — JSONPlaceholder Users Service

Automated API tests for the `/users` resource of the [JSONPlaceholder](https://jsonplaceholder.typicode.com) REST API, built as part of EPAM's Module 11 (API Automation) course task.

## Tech Stack

- Java 17
- [Rest Assured](https://rest-assured.io/) 6.0.1 — HTTP client & response validation
- TestNG 7.12.0 — test framework & parallel execution
- Gson 2.14.0 —  serializing Java objects
- Maven — build & dependency management

## What's Covered

- **Status code validation** — `GET /users` returns `200 OK`
- **Header validation** — `Content-Type` header exists and equals `application/json; charset=utf-8`
- **Body validation** — response is a JSON array containing exactly 10 users
- **Bonus: CRUD** — `POST`, `GET by id`, `PUT`, `DELETE` on `/users`

## Running the Tests

**Via IntelliJ IDEA:**
Right-click `testng.xml` → **Run 'testng.xml'**

**Via terminal:**
```bash
mvn clean test
```

Tests run in parallel (`parallel="methods"`, `thread-count="4"`, configured in `testng.xml`) — no shared mutable state between test methods, so execution order and concurrency don't affect results.

## Notes

- Base URL and endpoint paths are centralized in `Endpoints` to keep tests maintainable and avoid magic strings.