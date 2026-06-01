# task-api

A RESTful task management API built with Java 21, Spring Boot 3, and PostgreSQL. Features full CRUD operations, JWT-based authentication, and per-user task ownership enforcement.

## Tech Stack

- Java 21
- Spring Boot 3.5
- Spring Security
- Spring Data JPA + Hibernate
- PostgreSQL
- JWT (JJWT 0.11)
- Lombok
- Maven

## Features

- User registration and login with JWT authentication
- Create, read, update, and delete tasks
- Task ownership validation — users can only access their own tasks
- Input validation with meaningful error responses
- Stateless session management

## Project Structure

```
src/main/java/com/rafavinhas/taskapi/
  controller/    - REST endpoints
  service/       - Business logic
  repository/    - Database access
  model/         - JPA entities
  dto/           - Data transfer objects
  security/      - JWT filter, config
  exception/     - Global error handling
```

## Getting Started

### Prerequisites

- Java 21
- Maven
- PostgreSQL

### Setup

1. Clone the repository

```bash
git clone https://github.com/RafaVPDev/task-api.git
cd task-api
```

2. Create the database

```sql
CREATE DATABASE taskdb;
```

3. Copy the example properties file and fill in your values

```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

4. Run the application

```bash
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`.

## API Endpoints

### Auth

| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| POST | /auth/register | No | Create a new account |
| POST | /auth/login | No | Returns a JWT token |

### Tasks

| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| GET | /tasks | Yes | List all tasks for the logged-in user |
| GET | /tasks/{id} | Yes | Get a task by ID |
| POST | /tasks | Yes | Create a new task |
| PUT | /tasks/{id} | Yes | Update a task |
| DELETE | /tasks/{id} | Yes | Delete a task |

Authentication header: `Authorization: Bearer <token>`

## Usage Examples

### Register

```bash
POST /auth/register
Content-Type: application/json

{
  "username": "rafa",
  "password": "123456"
}
```

### Login

```bash
POST /auth/login
Content-Type: application/json

{
  "username": "rafa",
  "password": "123456"
}
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzM4N..."
}
```

### Create a Task

```bash
POST /tasks
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "Study Spring Boot",
  "description": "Review security config",
  "status": "PENDING"
}
```

Response:
```json
{
  "id": 1,
  "title": "Study Spring Boot",
  "description": "Review security config",
  "status": "PENDING",
  "createdAt": "2026-06-01T15:45:40"
}
```

## Task Status Values

| Value | Description |
|-------|-------------|
| PENDING | Task not started |
| IN_PROGRESS | Task in progress |
| DONE | Task completed |