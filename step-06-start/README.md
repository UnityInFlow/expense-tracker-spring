# Step 6 — Swagger UI

## What we have so far
A complete REST API with all CRUD operations and proper HTTP status codes.

## What we'll do
Add SpringDoc OpenAPI to generate Swagger UI documentation automatically.
Test the entire API from the browser — no curl needed!

## How to run
`./mvnw spring-boot:run`

Then open: http://localhost:8080/swagger-ui.html

## Tasks
Open `ExpenseController.kt` and complete the TODOs:
1. Add `@Tag(name = "Expenses", description = "Expense management API")` on the class
2. Add `@Operation(summary = "...")` on each endpoint

The SpringDoc dependency is already in `pom.xml` — Swagger UI appears automatically!
