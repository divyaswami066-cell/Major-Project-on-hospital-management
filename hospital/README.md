# NEXUS CARE - Smart Hospital Intelligence

A portfolio-grade Spring Boot and vanilla JavaScript hospital management application.

## Technology
- Java 21 and Spring Boot 4.2
- Spring Security with BCrypt and HTTP sessions
- Spring Data JPA, Hibernate, MySQL
- HTML5, CSS3 and vanilla JavaScript
- Maven

## Windows setup
1. Install MySQL and start MySQL.
2. Run `mysql -u root -p < database\hospital_management_db.sql`.
3. Confirm `application.properties` credentials:
   - URL: `jdbc:mysql://localhost:3306/hospital_management_db`
   - username: `root`
   - password: `MySQL123`
4. Start:
   - `mvnw.cmd spring-boot:run`
5. Open `http://localhost:8081/index.html`.

## Tests
`mvnw.cmd test`

## Demo accounts
| Username | Password | Role |
|---|---|---|
| admin | Admin@123 | ADMIN |
| reception | Reception@123 | RECEPTIONIST |
| doctor1 | Doctor@123 | DOCTOR |
| patient1 | Patient@123 | PATIENT |

Demo accounts and profiles are fictional and are disabled by Spring profile `prod`. Example SQL and local credentials should not be committed with real passwords.

## Main endpoint groups
- `/api/auth/*`
- `/api/departments`
- `/api/doctors`
- `/api/patients`
- `/api/appointments`
- `/api/medical-records`
- `/api/payments`
- `/api/dashboard/*`

The frontend is served directly from Spring Boot static resources, so no Node.js server is required.
