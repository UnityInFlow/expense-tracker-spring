# Step 5 — REST Best Practices (solution)

## What we learned
- Complete CRUD API: GET, POST, DELETE
- Proper HTTP status codes with ResponseEntity
- Filter endpoint (getAbove)
- Bulk delete endpoint
- Consistent response format (maps with descriptive keys)
- Service layer encapsulates all business logic

## Available endpoints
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

## Next step
Open `step-06-start/` for Swagger UI documentation.
