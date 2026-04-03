# Step 3 — HashMap + Service (solution)

## What we learned
- `@Service` = Spring managed component, automatically injected into controllers
- Constructor injection: `class ExpenseController(private val service: ExpenseService)`
- `HashMap<Int, Expense>` = key-value store, fast lookup by ID
- `database[id]` = returns the value or `null` if key doesn't exist
- `database.remove(id)` = deletes entry, returns removed value or `null`
- `.sumOf { it.amount }` = sums values using a lambda
- `@RequestBody` = reads JSON from the request body

## Test it
```bash
# Add expenses
curl -X POST http://localhost:8080/expenses \
  -H "Content-Type: application/json" \
  -d '{"description":"Lunch","amount":150}'

curl -X POST http://localhost:8080/expenses \
  -H "Content-Type: application/json" \
  -d '{"description":"Coffee","amount":50}'

# List all
curl http://localhost:8080/expenses

# Get total
curl http://localhost:8080/expenses/total

# Find by ID
curl http://localhost:8080/expenses/1

# Delete
curl -X DELETE http://localhost:8080/expenses/1
```

## Next step
Open `step-04-start/` for ResponseEntity and proper HTTP status codes.
