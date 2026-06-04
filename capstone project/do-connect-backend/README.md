# DoConnect Backend

A microservice-based Question & Answer platform built using Java Spring Boot, Spring Cloud, JWT Authentication, Eureka Service Discovery, API Gateway, H2 Database, and Swagger.

---

## Tech Stack

* Java 17
* Spring Boot
* Spring Cloud
* Spring Security
* JWT Authentication
* Spring Data JPA
* H2 Database
* Netflix Eureka
* Spring Cloud Gateway
* Spring Cloud Config Server
* OpenFeign
* Swagger / OpenAPI
* Maven

---

## Project Structure

```text
do-connect-backend
│
├── eureka-server
├── config-server
├── api-gateway
├── user-service
├── admin-service
├── question-service
├── answer-service
├── interaction-service
└── chat-service
```

---

## Features Implemented

### Authentication

* User Registration
* User Login
* Admin Registration
* Admin Login
* JWT Authentication
* Role-Based Authorization

### User Management

* Get User By Id
* Get All Users
* Update User
* Deactivate User

### Admin Management

* Get Admin By Id
* Get All Admins
* Update Admin
* Deactivate Admin

### Question Management

* Ask Question
* Search Question
* Update Question
* Delete Question
* Approve Question
* Reject Question
* Mark Question As Resolved

### Answer Management

* Post Answer
* Update Answer
* Delete Answer
* Approve Answer
* Reject Answer
* View Answers By Question
* View Answers By User

### Interaction Management

* Like Answer
* Unlike Answer
* Count Likes
* Comment On Answer
* Update Comment
* Delete Comment

### Chat Management

* Send Message
* View Conversation
* View Inbox
* View Sent Messages

### Microservices Infrastructure

* Eureka Service Discovery
* Config Server
* API Gateway
* Swagger Documentation
* H2 Database Per Service

---

## Prerequisites

Install:

```bash
java -version
mvn -version
git --version
```

Recommended Versions:

```text
Java 17+
Maven 3.9+
Git
Postman
VS Code / Eclipse / IntelliJ
```

---

## Clone Repository

```bash
git clone https://github.com/YOUR_GITHUB_USERNAME/do-connect-backend.git

cd do-connect-backend
```

Replace:

```text
YOUR_GITHUB_USERNAME
```

with your actual GitHub username.

---

## Start Services

Start the services in the following order.

### 1. Eureka Server

```bash
cd eureka-server
mvn spring-boot:run
```

Dashboard:

```text
http://localhost:8761
```

---

### 2. Config Server

```bash
cd config-server
mvn spring-boot:run
```

---

### 3. API Gateway

```bash
cd api-gateway
mvn spring-boot:run
```

Gateway URL:

```text
http://localhost:8080
```

---

### 4. User Service

```bash
cd user-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8081/swagger-ui.html
```

---

### 5. Admin Service

```bash
cd admin-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8082/swagger-ui.html
```

---

### 6. Question Service

```bash
cd question-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8083/swagger-ui.html
```

---

### 7. Answer Service

```bash
cd answer-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8084/swagger-ui.html
```

---

### 8. Interaction Service

```bash
cd interaction-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8085/swagger-ui.html
```

---

### 9. Chat Service

```bash
cd chat-service
mvn spring-boot:run
```

Swagger:

```text
http://localhost:8086/swagger-ui.html
```

---

## Eureka Verification

Open:

```text
http://localhost:8761
```

You should see:

```text
API-GATEWAY
CONFIG-SERVER
USER-SERVICE
ADMIN-SERVICE
QUESTION-SERVICE
ANSWER-SERVICE
INTERACTION-SERVICE
CHAT-SERVICE
```

---

## API Gateway Testing

Base URL:

```text
http://localhost:8080
```

Examples:

```text
POST /api/users/register
POST /api/users/login

POST /api/admins/register
POST /api/admins/login

POST /api/questions
PUT  /api/questions/{id}/approve

POST /api/answers
PUT  /api/answers/{id}/approve

POST /api/interactions/likes
POST /api/interactions/comments

POST /api/chats
```

Protected APIs require:

```text
Authorization: Bearer JWT_TOKEN
```

---

## Recommended Test Flow

1. Register User
2. Login User
3. Register Admin
4. Login Admin
5. Create Question
6. Approve Question
7. Create Answer
8. Approve Answer
9. Like Answer
10. Comment On Answer
11. Send Chat Message

---

## H2 Console

### User Service

```text
http://localhost:8081/h2-console
```

### Admin Service

```text
http://localhost:8082/h2-console
```

### Question Service

```text
http://localhost:8083/h2-console
```

### Answer Service

```text
http://localhost:8084/h2-console
```

### Interaction Service

```text
http://localhost:8085/h2-console
```

### Chat Service

```text
http://localhost:8086/h2-console
```

Default Credentials:

```text
Username: sa
Password:
```

---

## Build Project

Inside each microservice:

```bash
mvn clean install
```

---

## Notes

* Start Eureka Server first.
* Start Config Server before other microservices.
* API Gateway is the primary entry point for frontend applications.
* Swagger documentation is available for each service individually.
* Each service uses its own H2 database.
* JWT authentication is enabled across services.
* Inter-service validation is implemented using OpenFeign.

---

## Future Enhancements

* Email Notification Service
* React / Angular Frontend
* MySQL / PostgreSQL Database
* Docker Containerization
* Kubernetes Deployment
* CI/CD Pipeline

---

## Author

Developed as part of the Wipro NGA Java Full Stack Capstone Project.
