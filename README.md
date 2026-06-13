### Secure Employee Task Management System

## Developer Portfolio Link
# https://mohd-zabee.vercel.app/

# Note - 1. Application is developed in short period. So, there might be few issues & I will be resolving as soon as I got to know. To report any issues you can mail to - mohammedzabeeurrahman@gmail.com 
# 2. Application is deployed in Render for backend & vercel for frontend. As it is free version, application will be bit slow.
# 3. There might be possibility deployed application might not run while testing that is due to it is deployed in free version and server is not responding. But added all application screenshots.
# 4. Run application in incognito mode if any issues comes up.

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

# Screenshots of Application -
  1. Admin flow
  Login Screen & login with Admin credentials
  ![alt text](images/image-5.png)
  Enter the credentials
  ![alt text](images/image-6.png)
  We can see the Admin dashboard screen
  It contains - 
  - Employees - All employees list
  - Tasks - On click shows all tasks
  - Security - This is just added to show JWT Authentication done. Not clickable
  ![alt text](images/image-7.png)
  Now go to Employee page
  ![alt text](images/image-8.png)
  Note - If trying to delete employee first we need to delete tasks related to that employee otherwise application will not allow to delete.
  To create a Employee, these are the fields need to be added 
  ![alt text](images/image-9.png)
  Once Name, Email & password entered we can select role from dropdown if its Employee or Admin. Then we can click on save employee.
  ![alt text](images/image-10.png)
  Once we click on save, we can see employee is added
  ![alt text](images/image-11.png)
  Now we can edit Employee details or delete user(delete can be done only no tasksadded to that user).
  Here I have edited Employee name as "Mohd Zabee Test Edit", once I click on update Employee, we can see it is edited.
  ![alt text](images/image-12.png)
  Now let's navigate to Tasks
  ![alt text](images/image-13.png)
  Click on create task & fill all details
  ![alt text](images/image-14.png)
  Fill all the details & select Employee from dropdown(added both name & email as name can be same)
  ![alt text](images/image-15.png)
  We can see Task is created
  ![alt text](images/image-16.png)
  Once task is completed, we can edit task and make it as completed
  ![alt text](images/image-17.png)
  I have updated task to Done and status is updated now
  ![alt text](images/image-18.png)

  2. Employee Flow
  Use same login screen for Employee login & Enter credentials
  ![alt text](images/image-19.png)
  Employee contains only see My Tasks where he can see all tasks
  ![alt text](images/image-20.png)
  On click of dropdown employee can update status of task
  ![alt text](images/image-21.png)
  Update API will be directly called on dropdown selection it will save & show updated data
  ![alt text](images/image-22.png)


# Screenhots of Database structure
  ![alt text](images/image-23.png)
  We can see in this screenshot that password is not saved directly but encoded password will be stored.
  ![alt text](images/image-24.png)

# Screenshots of Unit Testing
Frontend 
  ![alt text](images/image-1.png)
  ![alt text](images/image-2.png)

Backend 
  ![alt text](images/image-3.png)
  ![alt text](images/image-4.png)

Deployment Screenshots
  Frontend - Vercel
  ![alt text](images/image-25.png)
  Deployments 
  ![alt text](images/image-26.png)
  Backend - Render
  postgresql
  ![alt text](images/image-27.png)
  web service
  ![alt text](images/image-28.png)
  Env variables set in webservice
  ![alt text](images/image-29.png)