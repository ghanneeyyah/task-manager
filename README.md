# 📋 Task Manager - README

Here's a professional README for your **Task Manager** project. This one is more advanced than the Calculator README because your Task Manager has richer features (JWT, MapStruct, custom exceptions, caching, actuator, roles).

---

```markdown
# 📋 Task Manager API

A production-grade **Spring Boot REST API** for managing projects and tasks with **JWT authentication**, **role-based access**, **custom exception handling**, **MapStruct mapping**, and **caching**. Built as a learning journey from beginner to intermediate Spring Boot developer.

---

## 📖 Table of Contents

- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Architecture](#-architecture)
- [Getting Started](#-getting-started)
- [API Endpoints](#-api-endpoints)
- [Project Structure](#-project-structure)
- [How It Works](#-how-it-works)
- [Exception Handling](#-exception-handling)
- [Caching Strategy](#-caching-strategy)
- [Monitoring](#-monitoring)
- [Testing](#-testing)
- [Roadmap](#-roadmap)
- [Author](#-author)

---

## ✨ Features

- 🔐 **JWT Authentication** — Stateless, secure token-based auth
- 🔒 **BCrypt Password Hashing** — Passwords never stored in plain text
- 👤 **User Management** — Registration, login, and profile handling
- 📁 **Project Management** — Create, update, delete, and view projects
- ✅ **Task Management** — Full CRUD on tasks with status, priority, and due dates
- 🔗 **Entity Relationships** — User → Projects → Tasks (cascading)
- 🎯 **Enums** — Type-safe `Status` (TODO, IN_PROGRESS, COMPLETED) and `Priority` (LOW, MEDIUM, HIGH)
- 🗺️ **MapStruct Mappers** — Clean entity ↔ DTO conversion
- ⚠️ **Custom Exception Hierarchy** — Domain-driven error handling
- ⚡ **Caching** — Spring Cache with per-user and per-project invalidation
- 📊 **Actuator** — Health checks, metrics, and custom health indicator
- 📅 **Due Date Tracking** — Overdue detection and days-until-due helpers

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.5.x |
| Security | Spring Security 6, JWT (jjwt 0.12.6), BCrypt |
| Persistence | Spring Data JPA, Hibernate |
| Database | MySQL 8 |
| Mapping | MapStruct 1.6.3 |
| Caching | Spring Cache |
| Monitoring | Spring Boot Actuator |
| Validation | Jakarta Bean Validation |
| Build Tool | Maven |
| Testing | JUnit 5, Spring Boot Test |

---

## 🏗️ Architecture

```
┌───────────────────────────────────────────────────────┐
│                    CLIENT (Postman / UI)               │
└──────────────────────────┬────────────────────────────┘
                           │ HTTP + JWT
                           ▼
┌───────────────────────────────────────────────────────┐
│                   SECURITY LAYER                       │
│   JwtFilter → SecurityFilterChain → SecurityContext    │
└──────────────────────────┬────────────────────────────┘
                           │
                           ▼
┌───────────────────────────────────────────────────────┐
│                  CONTROLLER LAYER                      │
│  UserController | ProjectController | TaskController   │
└──────────────────────────┬────────────────────────────┘
                           │  DTOs
                           ▼
┌───────────────────────────────────────────────────────┐
│                    SERVICE LAYER                       │
│  UserService | ProjectServices | TaskService           │
│  JwtService  | PasswordService                         │
│                  ⚡ Cached with @Cacheable             │
└──────────────────────────┬────────────────────────────┘
                           │  Entities via MapStruct
                           ▼
┌───────────────────────────────────────────────────────┐
│                  REPOSITORY LAYER                      │
│   UserRepo | ProjectRepo | TaskRepo                    │
└──────────────────────────┬────────────────────────────┘
                           │
                           ▼
┌───────────────────────────────────────────────────────┐
│                    MySQL Database                      │
│   users ──1:N──▶ project ──1:N──▶ task                 │
└───────────────────────────────────────────────────────┘
```

---

## 🚀 Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8+

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/task-manager.git
cd task-manager
```

### 2. Create the Database

```sql
CREATE DATABASE taskmngrdb;
```

### 3. Configure `application.properties`

```properties
spring.application.name=task-manager

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/taskmngrdb
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# JWT
jwt.secret=your-very-long-random-secret-key-at-least-32-characters
jwt.expiration=3600000

# Actuator
management.endpoints.web.exposure.include=*
management.endpoint.health.show-details=always

# Info
management.info.env.enabled=true
info.app.name=Task Manager application
info.app.version=1.0.0
info.app.author=Your Name
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

The app will start on `http://localhost:8080`.

---

## 📡 API Endpoints

### 👤 Authentication (`/api/auth`)

| Method | Endpoint | Description | Auth |
|---|---|---|---|
| POST | `/api/auth/registration` | Register a new user | ❌ |
| POST | `/api/auth/login` | Login and receive JWT token | ❌ |

**Register:**
```bash
curl -X POST http://localhost:8080/api/auth/registration \
  -H "Content-Type: application/json" \
  -d '{"username": "john", "password": "secret123"}'
```

**Login:**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "john", "password": "secret123"}'
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "message": "Login successful"
}
```

### 📁 Projects (`/api/projects`) 🔒

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/projects` | Create a new project |
| PUT | `/api/projects/{id}` | Update a project |
| GET | `/api/projects/getproject?username={username}` | Get all projects for a user |
| GET | `/api/projects/{name}?username={username}` | Get a project by name |

**Create a project:**
```bash
curl -X POST http://localhost:8080/api/projects \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "name": "Website Redesign",
    "description": "Q1 marketing site refresh",
    "userId": 1
  }'
```

### ✅ Tasks (`/api/task`) 🔒

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/task` | Create a task inside a project |
| PUT | `/api/task/{id}` | Update a task |

**Create a task:**
```bash
curl -X POST http://localhost:8080/api/task \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "title": "Design homepage hero",
    "description": "Bold, modern, responsive",
    "dueDate": "2025-11-01",
    "priority": "HIGH",
    "status": "TODO",
    "projectId": 1
  }'
```

---

## 📁 Project Structure

```
src/main/java/com/example/task_manager/
├── api/                        # REST controllers
│   ├── UserController.java
│   ├── ProjectController.java
│   └── TaskController.java
├── services/                   # Business logic
│   ├── UserService.java        # implements UserDetailsService
│   ├── ProjectServices.java    # ⚡ cached
│   ├── TaskService.java
│   ├── JwtService.java
│   ├── PasswordService.java    # BCrypt wrapper
│   └── LoginResponse.java
├── repositories/               # Spring Data JPA
│   ├── UserRepo.java
│   ├── ProjectRepo.java
│   └── TaskRepo.java
├── model/                      # JPA entities
│   ├── User.java
│   ├── Project.java
│   ├── Task.java
│   └── enums/
│       ├── Priority.java
│       └── Status.java
├── dto/                        # Request/Response objects
│   ├── CreateProjectRequest.java
│   ├── UpdateProjectRequest.java
│   ├── ProjectResponse.java
│   ├── CreateTaskRequest.java
│   ├── UpdateTaskRequest.java
│   ├── TaskResponse.java
│   └── ErrorResponse.java
├── mappers/                    # MapStruct interfaces
│   ├── ProjectMapper.java
│   └── TaskMapper.java
├── components/                 # Filters
│   └── JwtFilter.java
├── security/                   # Security configuration
│   └── SecurityConfig.java
└── exception/                  # Exception handling
    ├── AppException.java
    ├── NotFoundException.java
    ├── ConflictException.java
    ├── GlobalExceptionHandler.java
    └── domain/
        ├── UserNotFoundException.java
        ├── ProjectNotFoundException.java
        └── TaskNotFoundException.java
```

---

## 🧠 How It Works

### 1. Authentication Flow

```
1. User registers → password hashed with BCrypt → saved to DB
2. User logs in → password compared with hash
3. If valid → JwtService generates a signed JWT
4. Client sends JWT in `Authorization: Bearer <token>`
5. JwtFilter intercepts request → validates token → sets SecurityContext
6. Request proceeds to controller as an authenticated call
```

### 2. Security Configuration

```java
http.csrf(csrf -> csrf.disable())
    .authorizeHttpRequests(auth -> auth
        .requestMatchers("/api/auth/**").permitAll()
        .requestMatchers("/api/projects/**", "/api/task/**").authenticated()
        .anyRequest().authenticated()
    )
    .sessionManagement(session -> session
        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
    );
http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
```

### 3. Entity Relationships

```
User (1) ──── (N) Project (1) ──── (N) Task
```

- **User → Project**: `@OneToMany` with `cascade = ALL, orphanRemoval = true`
- **Project → Task**: `@OneToMany` with `cascade = ALL, orphanRemoval = true`
- **Task → Project**: `@ManyToOne` with `@JoinColumn(name = "project_id")`

### 4. Task Helper Methods

The `Task` entity exposes two derived properties:

```java
@Transient
public boolean isOverDue() {
    return LocalDate.now().isAfter(dueDate);
}

@Transient
public long daysUntilDue() {
    return LocalDate.now().until(dueDate, ChronoUnit.DAYS);
}
```

---

## ⚠️ Exception Handling

This project uses a **custom exception hierarchy** to produce clean, predictable error responses:

```
AppException (abstract, holds HTTP status)
├── NotFoundException (404)
│   ├── UserNotFoundException
│   ├── ProjectNotFoundException
│   └── TaskNotFoundException
└── ConflictException (409)
```

All exceptions are handled globally by `@ControllerAdvice`:

```java
@ExceptionHandler(AppException.class)
public ResponseEntity<ErrorResponse> handleAppException(AppException ex) {
    ErrorResponse error = new ErrorResponse();
    error.setStatus(ex.getStatusCode());
    error.setMessage(ex.getMessage());
    return ResponseEntity.status(ex.getStatusCode()).body(error);
}
```

**Example error response:**
```json
{
  "status": 404,
  "message": "Project with name Website Redesign not found"
}
```

---

## ⚡ Caching Strategy

Project lookups are cached per user and per project to speed up repeated reads:

```java
@Cacheable(value = "ProjectsByUser", key = "#username")
public ResponseEntity<List<ProjectResponse>> getAllProjects(String username) { ... }

@Cacheable(value = "Project", key = "#username + '_' + #projectName")
public ResponseEntity<ProjectResponse> getProjectByName(String username, String projectName) { ... }
```

Caches are **invalidated** on any write operation:

```java
@Caching(evict = {
    @CacheEvict(value = "ProjectsByUser", key = "#username"),
    @CacheEvict(value = "Project", key = "#username + '_' + #projectName")
})
public void deleteProject(String username, String projectName) { ... }
```

---

## 📊 Monitoring

### Actuator Endpoints

| Endpoint | Purpose |
|---|---|
| `/actuator/health` | App + DB health status |
| `/actuator/info` | App metadata (name, version, author) |
| `/actuator/metrics` | JVM, disk, HTTP, HikariCP metrics |

**Custom health indicator:**
```java
public class CustomHealthIndicator implements HealthIndicator {
    @Override
    public Health health() {
        return checkService()
            ? Health.up().withDetail("service", "available").build()
            : Health.down().withDetail("service", "unavailable").build();
    }
}
```

**Sample `/actuator/health` output:**
```json
{
  "status": "UP",
  "components": {
    "db": {
      "status": "UP",
      "details": {
        "database": "MySQL",
        "validationQuery": "isValid()"
      }
    }
  }
}
```

---

## 🧪 Testing

Run the test suite:

```bash
mvn test
```

**Current coverage:**
- ✅ `TaskManagerApplicationTests` — Context loads
- ✅ `UserServiceTest` — User creation & login

**Example test:**
```java
@SpringBootTest
@Transactional
public class UserServiceTest {
    @Autowired
    private UserService userService;

    @Test
    void TestCreateUser() {
        User user = new User("testUsers", "1234567");
        User savedUser = userService.createUser(user);
        assertEquals("testUsers", savedUser.getUsername());
    }
}
```

**Test results:**
```
Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

---

## 🗺️ Roadmap

- [ ] Add integration tests with MockMvc
- [ ] Add unit tests for ProjectService and TaskService
- [ ] Add pagination and sorting for project/task lists
- [ ] Add Swagger/OpenAPI documentation
- [ ] Add role-based access (ADMIN, USER)
- [ ] Add email notifications on task assignment
- [ ] Migrate to microservices with Eureka + API Gateway
- [ ] Dockerize the application
- [ ] Add CI/CD pipeline with GitHub Actions

---

## 👤 Author

**Ganiyat Olaiwon**
- GitHub: [@ghanneeyyah](https://github.com/ghanneeyyah)

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

---

## 🙏 Acknowledgments

- Built as a hands-on learning project to master Spring Boot best practices
- Uses industry-standard patterns: DTOs, mappers, custom exceptions, caching, and stateless JWT auth
```
