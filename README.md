# Student Management System (Java + Spring MVC + Hibernate + Thymeleaf)

A simple web application to manage students, courses, and fee payments. It runs on an embedded Tomcat server and renders UI with Thymeleaf. Persistence is via Hibernate using either in‑memory H2 (default) or MySQL.

## Features
- Manage Students: create, list, update name, delete, view details
- Manage Courses: create, list, update, delete
- Assign course to a student
- Record Payments and Refunds; list all payments or by student
- Web UI (Thymeleaf) and a basic health endpoint

## Tech Stack
- Java 11+
- Spring Framework 5 (Web MVC, Tx)
- Hibernate 5.x
- Thymeleaf 3
- Embedded Tomcat 9
- H2 (default) or MySQL 8
- Maven (build) and Docker/Compose (optional)

## Project Structure
```
src/
  main/
    java/com/example/studentmgmt/
      AppConfig.java         # DataSource, Hibernate SessionFactory, DAOs/Services
      WebConfig.java         # Spring MVC + Thymeleaf configuration
      WebServer.java         # Embedded Tomcat entrypoint (main class)
      MainApp.java           # Optional CLI runner for quick experiments
      web/                   # MVC controllers
        HomeController.java
        StudentController.java
        CourseController.java
        PaymentController.java
        HealthController.java
      dao/, service/, model/ # Persistence layer and domain objects
    resources/templates/     # Thymeleaf views (index, students, courses, payments)
Dockerfile
docker-compose.yml
pom.xml
```

## How to Run
You can run with Maven/Java (H2 by default) or via Docker Compose (with MySQL).

### Option A: Run locally with Maven (H2 by default)
1) Build the fat JAR:
```
mvn -DskipTests package
```
2) Run the web server (defaults: PORT=8080, H2 in‑memory):
```
java -jar target/student-mgmt-1.0.0-jar-with-dependencies.jar
```
3) Open http://localhost:8080

To use MySQL instead of H2, set environment variables before running:
```
set PORT=8080
set DB_URL=jdbc:mysql://localhost:3306/studentdb?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
set DB_USERNAME=app
set DB_PASSWORD=apppwd
set HIBERNATE_DDL_AUTO=update
set HIBERNATE_SHOW_SQL=true
java -jar target/student-mgmt-1.0.0-jar-with-dependencies.jar
```

### Option B: Run with Docker Compose (MySQL + app)
```
docker compose up --build
```
- App: http://localhost:8080 (or 9090 if `docker-compose.override.yml` is used)
- MySQL is exposed on 3306 with DB `studentdb` (user `app` / password `apppwd`).

Common override (port 9090):
```
docker compose -f docker-compose.yml -f docker-compose.override.yml up --build
```

### Option C: CLI demo (no web UI)
Run the simple console app to exercise services without HTTP:
```
java -cp target/student-mgmt-1.0.0-jar-with-dependencies.jar com.example.studentmgmt.MainApp
```

## Configuration
These environment variables are read by `AppConfig` and `WebServer`:
- PORT: web server port (default 8080)
- DB_URL: JDBC URL (default `jdbc:h2:mem:studentdb;DB_CLOSE_DELAY=-1;MODE=MySQL`)
- DB_USERNAME, DB_PASSWORD
- DB_DRIVER: optional (`com.mysql.cj.jdbc.Driver` or `org.h2.Driver`); auto-detected from `DB_URL` if omitted
- HIBERNATE_DDL_AUTO: `validate|update|create|create-drop` (default `update`)
- HIBERNATE_SHOW_SQL: `true|false` (default `true`)

## Endpoints
- GET `/` or `/index` → Home page
- GET `/students` → List + create students
- GET `/students/{id}` → View/update/assign/pay/refund for a student
- POST `/students` → Create student (form: `name`, `balance`)
- POST `/students/{id}/updateName` → Update student name
- POST `/students/{id}/assignCourse` → Assign course to student
- POST `/students/{id}/delete` → Delete student
- GET `/courses` → List + create courses
- POST `/courses` → Create course (form: `courseName`, `duration`)
- POST `/courses/{id}/update` → Update course
- POST `/courses/{id}/delete` → Delete course
- GET `/payments` → List all payments
- POST `/payments/pay` → Record payment (form: `studentId`, `amount`)
- POST `/payments/refund` → Record refund (form: `studentId`, `amount`)
- GET `/health` → Health check (`OK`)

## Development
- Build: `mvn -DskipTests package`
- Clean: `mvn clean`
- Run (dev, H2): `java -jar target/student-mgmt-1.0.0-jar-with-dependencies.jar`
- Main class (web): `com.example.studentmgmt.WebServer`

Notes:
- Thymeleaf templates are under `src/main/resources/templates`.
- Hibernate scans entities in `com.example.studentmgmt.model`.

## Troubleshooting
- Maven not found: install Maven and ensure it’s on PATH.
- MySQL connection errors: verify DB_URL/credentials and that MySQL is running; try `HIBERNATE_DDL_AUTO=update`.
- Port in use: change `PORT` or stop the conflicting process.

## License
Add your preferred license here.
