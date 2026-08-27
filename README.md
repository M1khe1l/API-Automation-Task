# API Automation — JSONPlaceholder Users Service

Automated API tests for the `/users` resource of the [JSONPlaceholder](https://jsonplaceholder.typicode.com) REST API, built as part of EPAM's Module 11 (API Automation) course task.

## Tech Stack

- Java 17
- [Rest Assured](https://rest-assured.io/) 5.4.0 — HTTP client & response validation
- TestNG 7.10.1 — test framework & parallel execution
- Hamcrest — assertion matchers
- Maven — build & dependency management

## Project Structure

src/test/java/
├── constants/
│ └── Endpoints.java # API base URL and endpoint paths
├── model/
│ └── User.java # POJO used for CRUD request/response bodies
├── tests/
│ ├── BaseTest.java # shared RequestSpecification setup
│ ├── UsersCrudTest.java # bonus: Create/Read/Update/Delete tests
│ ├── UsersResponseBodyTest.java
│ ├── UsersResponseHeaderTest.java
│ └── UsersStatusCodeTest.java
├── resources
  └── testng.xml # suite configuration (parallel execution)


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