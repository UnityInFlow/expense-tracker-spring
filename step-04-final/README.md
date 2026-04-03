# Step 4 — ResponseEntity + Error Handling (solution)

## What we learned
- `ResponseEntity` = wrapper to control HTTP status codes
- `ResponseEntity.ok(body)` = 200 OK with response body
- `ResponseEntity.notFound().build()` = 404 Not Found with no body
- Without ResponseEntity, Spring always returns 200 even for missing data
- `?.` safe call and `if (x != null)` for null handling
- `.filter { it.amount > threshold }` = collection filtering with lambda
- `database.size` = number of entries in a HashMap
- `database.clear()` = removes all entries

## Test it
```bash
# Add an expense first
curl -X POST http://localhost:8080/expenses \
  -H "Content-Type: application/json" \
  -d '{"description":"Lunch","amount":150}'

# 200 OK + expense
curl -v http://localhost:8080/expenses/1

# 404 Not Found
curl -v http://localhost:8080/expenses/999

# Filter by amount
curl http://localhost:8080/expenses/above/100

# Count
curl http://localhost:8080/expenses/count
```

## Next step
Open `step-05-start/` for full REST best practices.
