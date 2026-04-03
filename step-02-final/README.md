# Step 2 — Data Class (solution)

## What we learned
- `data class` = structured data model with automatic equals, hashCode, toString
- Spring Boot automatically converts `data class` instances to JSON
- `listOf(...)` = immutable list in Kotlin
- `.maxBy { it.amount }` = finds the element with the highest amount

## Test it
```
http://localhost:8080/expenses               → JSON array with 3 expenses
http://localhost:8080/expenses/most-expensive → {"id":3,"description":"Taxi","amount":320,"date":"2024-01-15"}
```

## Next step
Open `step-03-start/` for HashMap + Service (CRUD through HTTP).
