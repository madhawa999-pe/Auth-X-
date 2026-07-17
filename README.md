# Auth X 🔐

<p align="center">
  <b>A production-style Authentication & Authorization REST API built with Java and Spring Boot.</b><br>
  Secure your applications with JWT authentication, role-based authorization, profile management, password recovery, and interactive API documentation.
</p>

---

## 📖 Overview

Auth X is a backend-only authentication system designed to demonstrate industry-standard security practices using Spring Boot.

It provides a complete authentication foundation that can be integrated into web, mobile, or microservice applications.

The project follows a clean layered architecture and includes JWT authentication, role-based authorization, secure password hashing, profile management, password recovery, and Swagger documentation.

---

## ✨ Features

* User Registration
* JWT Authentication
* Role-Based Authorization (RBAC)
* User Profile Management
* Change Password
* Forgot & Reset Password
* BCrypt Password Encryption
* Global Exception Handling
* Swagger/OpenAPI Documentation
* Stateless Authentication
* Clean Layered Architecture

---

## 🛠 Technology Stack

| Technology           | Purpose                        |
| -------------------- | ------------------------------ |
| Java 17+             | Programming Language           |
| Spring Boot          | Backend Framework              |
| Spring Security      | Authentication & Authorization |
| JWT (JJWT)           | Token-based Authentication     |
| Spring Data JPA      | Data Access Layer              |
| Hibernate            | ORM                            |
| Microsoft SQL Server | Database                       |
| Swagger/OpenAPI      | API Documentation              |
| Maven                | Build Tool                     |
| Lombok               | Boilerplate Reduction          |

---

## 📂 Project Structure

```text
src/main/java/com/example/AuthX/
├── config/
├── controller/
├── dto/
├── entity/
├── exception/
├── repository/
├── security/
└── service/
```

---

## 🚀 Getting Started

### Prerequisites

* Java 17+
* Maven
* Microsoft SQL Server
* IntelliJ IDEA (Recommended)

### Clone Repository

```bash
git clone https://github.com/madhawa999-pe/authx.git

cd authx
```

### Create Database

```sql
CREATE DATABASE authx_db;
```

### Configure application.properties

```properties
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=authx_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

authx.jwt.secret=YOUR_SECRET_KEY
authx.jwt.expiration=86400000
```

### Run Project

```bash
mvn clean install

mvn spring-boot:run
```

Swagger UI

```
http://localhost:8080/swagger-ui/index.html
```

---

## 📌 REST API

### Authentication

| Method | Endpoint                  |
| ------ | ------------------------- |
| POST   | /api/auth/register        |
| POST   | /api/auth/login           |
| POST   | /api/auth/forgot-password |
| POST   | /api/auth/reset-password  |

### User

| Method | Endpoint                  |
| ------ | ------------------------- |
| GET    | /api/user/profile         |
| PUT    | /api/user/profile         |
| PUT    | /api/user/change-password |

### Admin

| Method | Endpoint             |
| ------ | -------------------- |
| GET    | /api/admin/dashboard |

---

## 🔐 Authentication Flow

1. Register a new account.
2. Login with username and password.
3. Receive a JWT token.
4. Send the token in the Authorization header.

```text
Authorization: Bearer <JWT_TOKEN>
```

5. Spring Security validates the token and authorizes access according to user roles.

---

## 🗄 Database Tables

* users
* roles
* user_roles
* password_reset_tokens

---

## 🔒 Security Features

* BCrypt password hashing
* JWT Authentication
* Stateless Security
* Role-Based Authorization
* Protected REST APIs
* Global Exception Handling

---

## 📈 Future Improvements

* Email Integration
* Refresh Tokens
* Docker Support
* Flyway Database Migration
* Unit Testing
* Integration Testing
* CI/CD Pipeline
* OAuth2 Login

---

## 👨‍💻 Author

**Madhawa**

Software Engineering Student at NIBM

Backend Developer | Java | Spring Boot

GitHub: https://github.com/madhawa999-pe

---

## ⭐ Support

If you found this project helpful, consider giving it a ⭐ on GitHub.
