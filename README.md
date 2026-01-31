# Auth (Login & Registration with Personal Info)

Small Spring Boot demo app that provides a simple username/password registration and login flow plus a personal information form.

## Tech stack

- Java 17
- Spring Boot 3.x (Web, Data JPA, Thymeleaf starter included)
- H2 in-memory database (default)
- Maven (wrapper included)

## Quick start (Windows - cmd.exe)

1. Open a command prompt in the project root (`Auth` folder).
2. Run the app with the bundled wrapper:

   .\mvnw.cmd spring-boot:run

   or build and run the jar:

   .\mvnw.cmd package
   java -jar target\Auth-0.0.1-SNAPSHOT.jar

3. Open a browser and visit:

   http://localhost:8123/

   - The login/registration UI is served from `src/main/resources/static/index.html`.
   - After successful login you are redirected to `personal-info.html`.

## Endpoints

- GET / -> forwards to `index.html` (login / register UI)
- POST /register -> register a new user (form fields: username, password, email)
- POST /login -> authenticate a user (form fields: username, password)
- POST /personal-info -> save personal information (name, dob, fieldOfInterest, teachableThings)
- H2 console: http://localhost:8123/h2-console (JDBC URL: `jdbc:h2:mem:testdb`, user `sa`, empty password)

## Data model

- `User` entity (id, username, password, email)
- `PersonalInfo` entity (id, name, dob, fieldOfInterest, teachableThings, user relationship)

Repositories use Spring Data JPA: `UserRepository`, `PersonalInfoRepository`.

## Notes / Known limitations

- This is a demo/miniproject. Passwords are stored as plain text in the database — not suitable for production. Add hashing (BCrypt) and proper authentication for real apps.
- No session or JWT-based authentication is implemented. The app uses simple redirect logic after login.
- H2 is configured in-memory; all data is lost when the application stops.

## Project structure (high level)

- `src/main/java/com/example/auth` — application and controllers
- `src/main/resources/static` — static UI (`index.html`, `personal-info.html`, `Style.css`)
- `pom.xml` — project dependencies and build

## Tests

A placeholder Spring Boot test exists at `src/test/java/com/example/auth/AuthApplicationTests.java`.

## License

Use as reference/demo. No license file included.

