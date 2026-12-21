# Hospital Management System (Spring Boot + JWT)

A secure REST API for user authentication and patient record management using Spring Boot, JWT, Spring Security, JPA, and MySQL.

> **Source code:** The complete runnable application is available in the [`develop` branch](https://github.com/dhanukarishika/HospitalManagementSystem/tree/develop). The `main` branch contains project documentation only.

## Features

- User registration and login
- BCrypt password encryption
- JWT generation and validation
- Protected patient management APIs
- Patient CRUD operations: Create, Read, Update, Delete
- MySQL database integration using Spring Data JPA
- Input validation and exception handling
- Automated testing using JUnit 5 and Mockito

## Tech Stack

- Java 17
- Spring Boot 3.5.16
- Spring Web
- Spring Security
- JWT (JJWT 0.12.6)
- Spring Data JPA / Hibernate
- MySQL
- Maven
- Lombok
- JUnit 5 and Mockito

## Project Architecture

```text
com.example.hms
├── config/
│   ├── JwtAuthenticationFilter.java
│   ├── JwtService.java
│   └── SecurityConfig.java
├── controller/
│   ├── AuthController.java
│   └── PatientController.java
├── dto/
├── entity/
├── repository/
├── service/
├── exception/
└── HmsApplication.java
```

### Main Modules

**Authentication Module**

Handles user registration, login, password encoding, JWT generation, JWT validation, and API security.

**Patient Module**

Provides secured REST endpoints for creating, viewing, updating, and deleting patient records.

## API Endpoints

### Authentication APIs

| Method | Endpoint | Description |
| --- | --- | --- |
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Log in and receive a JWT |

### Patient APIs (JWT Required)

| Method | Endpoint | Description |
| --- | --- | --- |
| POST | `/api/patients` | Add a patient |
| GET | `/api/patients` | Get all patients |
| GET | `/api/patients/{id}` | Get patient by ID |
| PUT | `/api/patients/{id}` | Update patient details |
| DELETE | `/api/patients/{id}` | Delete a patient |

Protected endpoints require the header:

`Authorization: Bearer YOUR_JWT_TOKEN`

## Setup and Installation

### 1. Clone the project

```bash
git clone -b develop https://github.com/dhanukarishika/HospitalManagementSystem.git
cd HospitalManagementSystem
```

### 2. Create MySQL database

```sql
CREATE DATABASE IF NOT EXISTS hospital_db;
```

### 3. Configure environment variables

In your terminal:

```bash
export DB_USERNAME=root
read -s "DB_PASSWORD?MySQL password: "
echo
export DB_PASSWORD
export JWT_SECRET="$(openssl rand -hex 32)"
```

The application uses these settings:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
server.port=8080
jwt.secret=${JWT_SECRET}
jwt.expiration=86400000
```

Never commit actual passwords or JWT signing secrets.

### 4. Run the application

```bash
mvn spring-boot:run
```

The backend runs at:

`http://localhost:8080`

## API Testing

Use Postman or cURL.

### Register User

**POST** `/api/auth/register`

```json
{
  "name": "Test User",
  "email": "user@example.com",
  "password": "TestPassword123"
}
```

### Login User

**POST** `/api/auth/login`

```json
{
  "email": "user@example.com",
  "password": "TestPassword123"
}
```

After successful login, copy the JWT token from the response and use it to access patient APIs.

### Add Patient

**POST** `/api/patients`

```json
{
  "name": "Test Patient",
  "age": 25,
  "gender": "FEMALE",
  "disease": "Fever",
  "address": "Chennai",
  "phoneNumber": "9876543210"
}
```

## Automated Testing

Run:

```bash
mvn clean test
```

**Verified local test results:**

- Tests run: 9
- Failures: 0
- Errors: 0
- Build: SUCCESS

The test suite covers application startup, JWT service, entity mapping, and patient service.

## Git Branching Strategy

| Branch | Purpose |
| --- | --- |
| `main` | README and project documentation |
| `develop` | Complete integrated application |
| `feature/UC1-entity-class` | JPA entities and MySQL mappings |
| `feature/UC2-jwt-authentication` | Authentication, JWT, and security |
| `feature/UC3-patient-crud` | Patient CRUD REST APIs |

Each feature branch was merged into `develop` after implementation.

## Project Scope

This is a learning-focused backend mini-project. It demonstrates authentication and protected CRUD operations.

It does not include a frontend, doctor management APIs, billing, or appointment scheduling APIs. It is not intended for storing real patient data or production use without additional security hardening.

## Author

**Rishika Dhanuka**
