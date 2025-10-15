# LearningTogether - Full Monolithic Spring Boot (H2 + JWT)

This project is a full-fledged starter monolith for LearningTogether with the following features:

- Java 21, Spring Boot 3.5.6
- H2 in-memory database
- JWT authentication (JwtUtil + JwtFilter)
- Auth endpoints: /auth/signup, /auth/login
- Notes: file upload, list, delete
- Analytics: record/list events
- File storage in ./uploads

## Run
- Build: mvn clean package
- Run: mvn spring-boot:run
- H2 console: http://localhost:8080/h2-console
  JDBC URL: jdbc:h2:mem:learningtogether
  User: sa
  Password: (empty)

Change jwt.secret in application.properties before using in production.
