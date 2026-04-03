# Step 6 — Swagger UI (solution)

## FINAL STATE

## What we learned
- SpringDoc generates API documentation automatically from code
- Swagger UI at http://localhost:8080/swagger-ui.html
- `@Operation` — endpoint description
- `@Tag` — endpoint grouping
- No more curl needed — test everything from the browser!

## Complete API
Open http://localhost:8080/swagger-ui.html after running the app.

## What's next?
**Session 2** adds SQLite database so data survives restart:
→ https://github.com/UnityInFlow/expense-tracker-workshop-02

## Recap
```
Step 1: @RestController   → HTTP endpoints
Step 2: data class        → JSON responses
Step 3: HashMap + Service → CRUD operations
Step 4: ResponseEntity    → proper HTTP status codes
Step 5: REST practices    → complete API
Step 6: SpringDoc         → Swagger UI documentation
```
