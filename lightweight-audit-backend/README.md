# Lightweight Audit Backend

Spring Boot 3 + Maven + MySQL backend for a **Lightweight Audit Dashboard Integrated with an Issue Status Management System**.

## Features
- JWT authentication with Spring Security
- Role-based access control for ADMIN, MANAGER, EMPLOYEE, AUDITOR
- Admin user lifecycle APIs
- Manager project and issue management
- Employee issue status updates
- Read-only auditor dashboard APIs
- Centralized audit logging with backend search, filtering, sorting, and pagination

## Project Structure
- `config` - security and JPA config
- `controller` - REST APIs
- `dto` - request and response models
- `entity` - JPA entities
- `enums` - system enums
- `exception` - centralized exception handling
- `repository` - Spring Data JPA repositories
- `security` - JWT and user details components
- `service` - business interfaces and implementations

## Requirements
- Java 17+
- Maven 3.9+
- MySQL 8+

## Setup
1. Create a MySQL database or use the auto-create URL in `application.yml`.
2. Update `spring.datasource.username` and `spring.datasource.password`.
3. Install Maven if not available.
4. Run:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

## Core APIs
### Auth
- `POST /api/auth/login`
- `POST /api/auth/reset-password?username={username}`

### Admin
- `POST /api/admin/users`
- `PATCH /api/admin/users/{id}/status?active=true|false`

### Manager
- `POST /api/manager/projects`
- `GET /api/manager/projects`
- `POST /api/manager/issues`
- `PUT /api/manager/issues/{id}`

### Employee
- `GET /api/employee/issues`
- `PATCH /api/employee/issues/{id}/status`

### Auditor
- `GET /api/auditor/audit-logs?username=&role=&actionType=&startDate=&endDate=&page=0&size=10&sortBy=timestamp&direction=desc`

## Notes
- The app returns entities directly for faster generation; for production, add response DTO mapping.
- Temporary password generation is implemented, but email sending is not yet connected.
- Move JWT secret and DB credentials to environment variables before deployment.
- Add migration tooling like Flyway or Liquibase before production use.
