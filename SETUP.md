# Setup Guide

## Requirements

| Tool | Version | Download |
|------|---------|----------|
| JDK 21 | 21+ | https://adoptium.net |
| IntelliJ IDEA | Community or Ultimate | https://www.jetbrains.com/idea/ |

No Maven installation needed — the project includes `mvnw` (Maven Wrapper).

---

## First Run

**1. Open the project in IntelliJ IDEA:**

- File → Open
- Select the `step-01-start` folder
- Click OK → Trust Project
- Wait for the indexing bar to finish (dependencies download automatically)

**2. Run the application:**

Open a terminal in IntelliJ (View → Tool Windows → Terminal) and run:

```bash
./mvnw spring-boot:run
```

On Windows:
```
mvnw.cmd spring-boot:run
```

**3. Open in browser:**

```
http://localhost:8080/hello
```

You should see: `Hello, welcome to the workshop!`

**4. Stop the application:**

Press `Ctrl+C` in the terminal.

---

## Troubleshooting

**`Permission denied: ./mvnw`**
```bash
chmod +x mvnw
```

**`JAVA_HOME not set` or wrong Java version**

Check your Java version:
```bash
java -version
```

Should show: `openjdk version "21.x.x"`

If not, install JDK 21 from https://adoptium.net and set `JAVA_HOME`.

**Port 8080 already in use**

Another application is using port 8080. Stop it, or change the port in `src/main/resources/application.yaml`:
```yaml
server:
  port: 8081
```

Then use `http://localhost:8081/hello`.

---

## How to switch between steps

Each step is a separate folder. To move to the next step:

1. Stop the current app (`Ctrl+C`)
2. In IntelliJ: File → Open → select the new step folder
3. Run `./mvnw spring-boot:run` again

---

## Test endpoints

| Step | URL | Expected response |
|------|-----|-------------------|
| 1 | http://localhost:8080/hello | `Hello, welcome to the workshop!` |
| 1 | http://localhost:8080/hello/Jan | `Hello Jan, welcome to the workshop!` |
| 1 | http://localhost:8080/vat/100 | `{"original":100,"withVat":121}` |
| 2+ | http://localhost:8080/expenses | JSON array |
| 6 | http://localhost:8080/swagger-ui.html | Swagger UI |
