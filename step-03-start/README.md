# Step 3 — HashMap + Service

## What we have so far
- Step 1: HelloController basics
- Step 2: Expense data class, hardcoded list

## What we'll do
Replace the hardcoded list with a HashMap-based service.
Add POST and DELETE endpoints for full CRUD.

## How to run
`./mvnw spring-boot:run`

Test with curl or Postman:
```bash
# Add an expense
curl -X POST http://localhost:8080/expenses \
  -H "Content-Type: application/json" \
  -d '{"description":"Lunch","amount":150}'

# List all
curl http://localhost:8080/expenses

# Delete
curl -X DELETE http://localhost:8080/expenses/1
```

## Tasks
1. Complete TODO methods in `ExpenseService.kt`
2. Complete TODO endpoints in `ExpenseController.kt`
