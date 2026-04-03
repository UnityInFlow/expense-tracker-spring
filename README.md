# Step 5 — REST Best Practices

## What we have so far
- Step 1: HelloController basics
- Step 2: Expense data class, JSON responses
- Step 3: ExpenseService with HashMap, full CRUD
- Step 4: ResponseEntity, proper HTTP status codes

## What we'll do
Complete the REST API with filter and bulk delete operations.
Every endpoint follows REST conventions.

## How to run
`./mvnw spring-boot:run`

## Tasks
1. Implement `deleteAll()` in `ExpenseService.kt`
2. Add the `GET /expenses/above/{threshold}` endpoint in `ExpenseController.kt`
3. Add the `DELETE /expenses` endpoint in `ExpenseController.kt`

## Target API
```
GET    /expenses              — list all
GET    /expenses/{id}         — find by ID (200 or 404)
GET    /expenses/total        — total amount
GET    /expenses/count        — number of expenses
GET    /expenses/above/{n}    — filter by amount
POST   /expenses              — add new (JSON body)
DELETE /expenses/{id}         — delete by ID
DELETE /expenses              — delete all
```
