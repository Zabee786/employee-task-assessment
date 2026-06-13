### Secure Employee Task Management System

## Developer Portfolio Link
# https://mohd-zabee.vercel.app/

# Note - 1. Application is developed in short period. So, there might be few issues & I will be resolving as soon as I got to know. To report any issues you can mail to - mohammedzabeeurrahman@gmail.com 
# 2. Application is deployed in Render for backend & vercel for frontend. As it is free version, application will be bit slow.

# Frontend URL (Use this URL to test application) - https://employee-task-assessment.vercel.app/
# Backend URL (Deployed backend url integrated with frontend) - https://employee-task-assessment.onrender.com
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
- Responsive professional React UI

## Tech Stack
Backend: Java 17, Spring Boot 3, Spring Security, JWT, Spring Data JPA, H2, Maven.
Frontend: React, Vite, React Router, Axios, custom CSS.

## Default Credentials
Admin: `admin@gmail.com` / `Admin@123`
Employee: `employee@gmail.com` / `Employee@123`
Employee 2: `mohammedzabeeurrahman@gmail.com` / `Zabee@123`

## Backend Setup
```bash
cd backend
mvn spring-boot:run
```
Backend runs at `http://localhost:8080`.

Swagger: `http://localhost:8080/swagger-ui.html`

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
  "username": "admin@gmail.com",
  "userId": 1,
  "name": "Admin User"
}
```

- Default users added for adding screenshots in github.
- Amin can create employees

## Screenshots added in GitHub
1. Login page
2. Admin dashboard
3. Employee list
4. Task list
5. Create task page
6. Employee my tasks page

# Screenshots of Unit Testing
Frontend 
![alt text](image-1.png)
![alt text](image-2.png)

Backend 
![alt text](image-3.png)
![alt text](image-4.png)