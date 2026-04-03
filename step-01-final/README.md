# Step 1 — First Controller (solution)

## What we learned
- `@RestController` = class that handles HTTP requests
- `@GetMapping("/path")` = responds to GET requests
- `@PathVariable` = URL parameter → Kotlin variable
- `val` = immutable variable (use as default)
- `$variable` = string template
- Spring Boot automatically converts `Map` to JSON

## Test it
```
http://localhost:8080/hello         → "Hello, welcome to the workshop!"
http://localhost:8080/hello/Jan     → "Hello Jan, welcome to the workshop!"
http://localhost:8080/vat/100       → {"original":100,"withVat":121}
```

## Next step
Open `step-02-start/` for Data classes via HTTP.
