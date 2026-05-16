# 🎓 Student REST API — Spring Boot
**Built by: Akula Piyush Datta**

A production-ready RESTful API for Student Management built with Spring Boot, JPA, and H2 in-memory database.

---

## 🚀 How to Run

### Prerequisites
- Java 17+ installed
- Maven 3.6+ installed (or use the included `mvnw` wrapper)

### Steps
```bash
# 1. Navigate to project folder
cd StudentAPI

# 2. Build the project
mvn clean install

# 3. Run the application
mvn spring-boot:run
```

App starts at: **http://localhost:8080**

---

## 📡 API Endpoints

Base URL: `http://localhost:8080/api/students`

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| GET | `/api/students/email/{email}` | Get by email |
| GET | `/api/students/branch/{branch}` | Get by branch |
| GET | `/api/students/semester/{sem}` | Get by semester |
| GET | `/api/students/toppers` | Get CGPA > 8.0 |
| GET | `/api/students/count` | Total count |
| POST | `/api/students` | Create student |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

---

## 📥 Sample POST Request Body

```json
{
  "name": "Akula Piyush Datta",
  "email": "piyush@example.com",
  "branch": "AI & Data Science",
  "semester": 2,
  "cgpa": 8.5
}
```

---

## 🧪 Test with cURL

```bash
# Get all students
curl http://localhost:8080/api/students

# Get student by ID
curl http://localhost:8080/api/students/1

# Create new student
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Test User","email":"test@mail.com","branch":"CSE","semester":3,"cgpa":7.5}'

# Update student
curl -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Updated Name","email":"updated@mail.com","branch":"CSE","semester":4,"cgpa":8.0}'

# Delete student
curl -X DELETE http://localhost:8080/api/students/1

# Get top performers
curl http://localhost:8080/api/students/toppers

# Get by branch
curl http://localhost:8080/api/students/branch/CSE
```

---

## 🗄️ H2 Database Console

Access the visual database console at:
**http://localhost:8080/h2-console**

| Field | Value |
|-------|-------|
| JDBC URL | `jdbc:h2:mem:studentdb` |
| Username | `sa` |
| Password | *(leave blank)* |

---

## 🏗️ Project Architecture

```
StudentAPI/
├── src/main/java/com/piyush/studentapi/
│   ├── StudentApiApplication.java   ← Entry point
│   ├── DataLoader.java              ← Sample data
│   ├── controller/
│   │   ├── StudentController.java   ← REST endpoints
│   │   └── GlobalExceptionHandler.java
│   ├── service/
│   │   └── StudentService.java      ← Business logic
│   ├── repository/
│   │   └── StudentRepository.java   ← DB operations
│   └── model/
│       └── Student.java             ← Entity class
├── src/main/resources/
│   └── application.properties       ← Config
└── pom.xml                          ← Dependencies
```

---

## 🛠️ Tech Stack

| Technology | Purpose |
|-----------|---------|
| Spring Boot 3.2 | Framework |
| Spring Data JPA | ORM / Database layer |
| H2 Database | In-memory DB (no setup) |
| Maven | Build tool |
| Java 17 | Language |

---

## 📌 Key Concepts Demonstrated

- ✅ RESTful API design (GET, POST, PUT, DELETE)
- ✅ Layered architecture (Controller → Service → Repository)
- ✅ JPA Entity mapping
- ✅ Input validation with `@Valid`
- ✅ Global exception handling
- ✅ Dependency Injection (`@Autowired`)
- ✅ Spring Data JPA derived queries
- ✅ H2 in-memory database
- ✅ CORS configuration
- ✅ HTTP status codes (200, 201, 400, 404)
