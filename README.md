# Task Manager

Spring Boot Task Manager API with JWT security.

Features:
- User registration and login (JWT)
- Role-based model (ROLE_USER, ROLE_ADMIN)
- CRUD operations for tasks (each task belongs to a user)
- H2 in-memory database for development

Running:

Build and run with Maven:

```powershell
mvn clean package
mvn spring-boot:run
```

Default server: http://localhost:8080
H2 console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:taskdb)

API endpoints:
- POST /api/auth/register -> register new user (body: username, email, password)
- POST /api/auth/login -> login (body: usernameOrEmail, password) -> returns JWT
- GET /api/tasks -> list tasks for current user (requires Bearer token)
- POST /api/tasks -> create a task (requires Bearer token)
- PUT /api/tasks/{id} -> update task (owner only)
- DELETE /api/tasks/{id} -> delete task (owner only)

Notes:
- This is a minimal starter implementation. Consider adding refresh tokens, role management endpoints, pagination, and tests.
# Task-Manager
