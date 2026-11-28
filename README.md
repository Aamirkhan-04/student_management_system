# Student Management System

A backend-focused Student Management System built using **Java, Spring Boot, Spring Security, JWT and MySQL**. The application is designed to manage students, teachers, courses, enrollments, attendance and academic marks through RESTful APIs.

## Overview

The Student Management System provides a secure backend architecture with role-based access control. It uses Spring Security for authentication and authorization and JSON Web Tokens (JWT) for stateless authentication.

The application supports three user roles: **ADMIN, TEACHER and STUDENT**, with access controlled according to user roles and permissions.

## Tech Stack

- **Language:** Java
- **Backend Framework:** Spring Boot
- **Security:** Spring Security
- **Authentication:** JWT (JSON Web Token)
- **ORM:** Hibernate
- **Data Access:** Spring Data JPA
- **Database:** MySQL
- **API Architecture:** RESTful APIs
- **Build Tool:** Maven
- **API Testing:** Postman
- **Version Control:** Git & GitHub

## Core Features

### Authentication & Security
- User registration and login.
- JWT-based authentication.
- Stateless authentication using Spring Security.
- Role-based authorization for ADMIN, TEACHER and STUDENT.
- Secure password handling.

### Student Management
- Student profile management.
- Student details and academic information.
- Student-specific access to relevant resources.

### Teacher Management
- Teacher profile management.
- Employee number and department information.
- Teacher-related course management.

### Course Management
- Create and update courses.
- Assign teachers to courses.
- Manage active courses.
- Access courses according to user roles.

### Enrollment Management
- Student course enrollment.
- Enrollment status management.
- Prevent duplicate enrollment for the same student and course.

### Attendance Management
- Maintain attendance records.
- Support attendance statuses: PRESENT, ABSENT, LATE and EXCUSED.
- Associate attendance records with student enrollments.

### Marks Management
- Store student assessment marks.
- Maintain maximum marks and obtained marks.
- Associate marks with student enrollments.

## User Roles

| Role | Description |
|---|---|
| ADMIN | Administrative access to manage system resources. |
| TEACHER | Access to assigned teaching-related resources. |
| STUDENT | Access to student-related resources and enrolled courses. |

## Project Architecture

The project follows a layered backend architecture to keep responsibilities separated.

- **Controller Layer:** Handles incoming HTTP requests and API responses.
- **Service Layer:** Contains business logic and application rules.
- **Repository Layer:** Handles database operations using Spring Data JPA.
- **Entity Layer:** Represents database tables and relationships.
- **DTO Layer:** Handles request and response data transfer.
- **Security Layer:** Manages JWT authentication and role-based authorization.

## Database

The application uses MySQL for persistent data storage and Hibernate/JPA for object-relational mapping.

Database name:

`springsecuritydb`

## Getting Started

### Prerequisites

- Java Development Kit (JDK) compatible with the project.
- MySQL Server.
- Maven.
- Postman (for API testing).

### 1. Clone the Repository

```bash
git clone https://github.com/Aamirkhan-04/student_management_system.git
```

### 2. Open the Project

Open the cloned project in your preferred Java IDE, such as Spring Tool Suite, IntelliJ IDEA or Eclipse.

### 3. Configure MySQL

Create the database:

```sql
CREATE DATABASE springsecuritydb;
```

Configure your MySQL connection details in `application.properties` according to your local environment.

### 4. Configure JWT Secret

Set the `JWT_SECRET` environment variable before running the application.

Keep your actual JWT secret private. Do not commit secrets or database passwords to GitHub.

### 5. Run the Application

```bash
mvn spring-boot:run
```

The application runs on:

`http://localhost:8080`

## API Testing

REST APIs can be tested using Postman.

For protected endpoints, authenticate first and include the JWT access token in the request's Authorization header.

## Learning Outcomes

Through this project, I am strengthening my practical understanding of:

- Java and object-oriented programming.
- Spring Boot application development.
- Spring Security and JWT authentication.
- Role-based access control.
- REST API development.
- Hibernate and Spring Data JPA.
- MySQL database integration.
- DTO-based request and response handling.
- Layered architecture and backend application design.

## Author

**Mohammad Aamir**

Java Full Stack Developer

- GitHub: [Aamirkhan-04](https://github.com/Aamirkhan-04)