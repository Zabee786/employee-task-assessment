# Secure Employee Task Management System

# Note - Application is developed in short period. So, there might be few issues & I will be resolving as soon as I got to know. To report any issues you can mail to - mohammedzabeeurrahman@gmail.com
A complete full stack assessment project based on the PDF requirements: Spring Boot + Spring Security + JWT backend and React professional UI frontend.

## Features
- JWT login and protected routes
- ADMIN and EMPLOYEE roles
- Admin can create employees and manage all tasks
- Employee can view only assigned tasks and update own task status
- BCrypt password encryption
- DTO-based REST responses
- Bean Validation and global exception handling
- Swagger/OpenAPI documentation
- H2 database for quick local review
- Responsive professional React UI

## Tech Stack
Backend: Java 17, Spring Boot 3, Spring Security, JWT, Spring Data JPA, H2, Maven.
Frontend: React, Vite, React Router, Axios, custom CSS.

## Default Credentials
Admin: `admin@example.com` / `Admin@123`
Employee: `employee@example.com` / `Employee@123`
Employee 2: `mohammedzabeeurrahman@gmail.com` / `Zabee@123`

## Backend Setup
```bash
cd backend
mvn spring-boot:run
```
Backend runs at `http://localhost:8080`.

Swagger: `http://localhost:8080/swagger-ui.html`
H2 Console: `http://localhost:8080/h2-console`
JDBC URL: `jdbc:h2:mem:employeedb`

## Frontend Setup
```bash
cd frontend
npm install
npm run dev
```
Frontend runs at `http://localhost:5173`.

Admin can edit employees and tasks from list pages (`Edit` links reuse the create forms).

## Running Tests
Backend (JUnit + JaCoCo, 80%+ line coverage enforced):
```bash
cd backend
mvn test verify
```

Frontend (Vitest + Testing Library, 80%+ coverage enforced):
```bash
cd frontend
npm install
npm run test:coverage
```

## Important API Endpoints
- `POST /api/auth/login`
- `POST /api/auth/register`
- `POST /api/employees`
- `GET /api/employees`
- `GET /api/employees/{id}`
- `PUT /api/employees/{id}`
- `DELETE /api/employees/{id}`
- `POST /api/tasks`
- `GET /api/tasks`
- `GET /api/tasks/{id}`
- `PUT /api/tasks/{id}`
- `DELETE /api/tasks/{id}`
- `GET /api/tasks/my-tasks`
- `PUT /api/tasks/{id}/status`

## Login Response Format
```json
{
  "token": "jwt-token-here",
  "role": "ADMIN",
  "username": "admin@example.com",
  "userId": 1,
  "name": "Admin User"
}
```

- H2 is used for faster local review.
- Default users added for adding screenshots in github.
- Public registration is enabled, but Admin can also create employees.

## Screenshots added in GitHub
1. Login page
2. Admin dashboard
3. Employee list
4. Task list
5. Create task page
6. Employee my tasks page

