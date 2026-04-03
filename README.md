# Step 4 — ResponseEntity + Error Handling

## What we have so far
- Step 1: HelloController basics
- Step 2: Expense data class, JSON responses
- Step 3: ExpenseService with HashMap, full CRUD

## What we'll do
Return proper HTTP status codes with `ResponseEntity`.
Right now, when an expense is not found, we return 200 with an empty body.
We should return 404 instead.

## How to run
`./mvnw spring-boot:run`

```bash
# Should return 200 + expense
curl -v http://localhost:8080/expenses/1

# Should return 404 after fixing the TODO
curl -v http://localhost:8080/expenses/999
```

## Tasks
1. Complete TODO methods in `ExpenseService.kt` (getAbove, count, deleteAll)
2. Update `findById` in `ExpenseController.kt` to use `ResponseEntity`
