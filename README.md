# Task Management REST API

A RESTful Task Management application developed using **Java 21, Spring Boot 4 and PostgreSQL**. This application allows users to create, retrieve, update and delete tasks through REST APIs, with input validation, centralized exception handling and automated testing.

## Project Overview

The Task Management API provides a simple and structured way to manage daily tasks and track their progress.

Each task contains a title, status and creation timestamp. Tasks can move through three statuses:

- `TODO`
- `IN_PROGRESS`
- `COMPLETED`

The application follows a layered architecture to maintain separation of concerns and make the code easier to maintain and test.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot 4 | Backend application framework |
| Spring Web MVC | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Maven | Dependency management and build |
| Jakarta Bean Validation | Request validation |
| JUnit 5 | Unit testing |
| Mockito | Mock-based testing |
| MockMvc | API/controller testing |
| Postman | API testing |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control |

## Features

- Create tasks with a required title.
- Retrieve all tasks.
- Retrieve individual tasks using their ID.
- Update task status.
- Delete tasks using their ID.
- Automatically assign `TODO` status when creating a task.
- Automatically record task creation timestamps.
- Validate required fields and title length.
- Handle invalid JSON and unsupported status values.
- Provide meaningful HTTP status codes.
- Centralized exception handling.
- Unit, controller and integration testing.

## Application Architecture

The application follows a layered architecture:

```text
                 Client / Postman
                        |
                        v
                 TaskController
                        |
                        v
                   TaskService
                        |
                        v
                 TaskRepository
                        |
                        v
                   PostgreSQL
```

### Layer Responsibilities

**Controller Layer**
- Exposes REST API endpoints.
- Accepts and validates HTTP requests.
- Returns appropriate HTTP responses.

**Service Layer**
- Implements task management business logic.
- Handles task creation, retrieval, status updates and deletion.
- Handles task-not-found scenarios.

**Repository Layer**
- Uses Spring Data JPA for database operations.
- Communicates with the PostgreSQL database.

**Entity Layer**
- Defines the Task database entity.
- Defines the TaskStatus enumeration.

**DTO Layer**
- Handles incoming request data.
- Controls the structure of API responses.
- Separates API data from database entities.

**Exception Layer**
- Handles application exceptions centrally.
- Returns structured error responses.

## Project Structure

```text
task-management/
│
├── src/
│   ├── main/
│   │   ├── java/com/example/taskmanagement/
│   │   │   │
│   │   │   ├── controller/
│   │   │   │   └── TaskController.java
│   │   │   │
│   │   │   ├── service/
│   │   │   │   └── TaskService.java
│   │   │   │
│   │   │   ├── repository/
│   │   │   │   └── TaskRepository.java
│   │   │   │
│   │   │   ├── entity/
│   │   │   │   ├── Task.java
│   │   │   │   └── TaskStatus.java
│   │   │   │
│   │   │   ├── dto/
│   │   │   │   ├── CreateTaskRequest.java
│   │   │   │   ├── UpdateTaskStatusRequest.java
│   │   │   │   └── TaskResponse.java
│   │   │   │
│   │   │   ├── exception/
│   │   │   │   ├── TaskNotFoundException.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   │
│   │   │   └── TaskManagementApplication.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       └── application-test.properties
│   │
│   └── test/
│       └── java/com/example/taskmanagement/
│           ├── service/
│           │   └── TaskServiceTest.java
│           │
│           ├── controller/
│           │   └── TaskControllerTest.java
│           │
│           └── integration/
│               └── TaskIntegrationTest.java
│
├── .gitignore
├── pom.xml
└── README.md
```

## Database Design

**Table: `tasks`**

| Column | Data Type | Description |
|---|---|---|
| id | BIGINT | Primary key, auto-generated |
| title | VARCHAR(150) | Task title |
| status | VARCHAR(20) | Current task status |
| created_at | TIMESTAMP | Task creation timestamp |

### Status Values

| Status | Description |
|---|---|
| TODO | Task is newly created |
| IN_PROGRESS | Task is currently being worked on |
| COMPLETED | Task has been completed |

## REST API Endpoints

Base URL:

```text
http://localhost:8080/api/tasks
```

| HTTP Method | Endpoint | Description | Status Code |
|---|---|---|---|
| POST | `/api/tasks` | Create a task | 201 Created |
| GET | `/api/tasks` | Retrieve all tasks | 200 OK |
| GET | `/api/tasks/{id}` | Retrieve task by ID | 200 OK |
| PATCH | `/api/tasks/{id}/status` | Update task status | 200 OK |
| DELETE | `/api/tasks/{id}` | Delete task by ID | 204 No Content |

### 1. Create a Task

**POST** `/api/tasks`

Request:

```json
{
  "title": "Learn Spring Boot"
}
```

Sample response:

```json
{
  "id": 1,
  "title": "Learn Spring Boot",
  "status": "TODO",
  "createdAt": "2026-12-31T10:30:00"
}
```

### 2. Retrieve All Tasks

**GET** `/api/tasks`

### 3. Retrieve Task by ID

**GET** `/api/tasks/1`

### 4. Update Task Status

**PATCH** `/api/tasks/1/status`

Request:

```json
{
  "status": "COMPLETED"
}
```

### 5. Delete a Task

**DELETE** `/api/tasks/1`

Successful deletion returns `204 No Content`.

## Validation and Exception Handling

The application implements request validation using Jakarta Bean Validation.

Validation rules include:

- Task title cannot be null, empty or blank.
- Task title cannot exceed 150 characters.
- Task status is required when updating a task.
- Only supported task status values are accepted.
- Requests for nonexistent tasks return an appropriate error.

### HTTP Error Handling

| HTTP Status | Scenario |
|---|---|
| 400 Bad Request | Invalid or missing input |
| 404 Not Found | Task does not exist |
| 500 Internal Server Error | Unexpected application error |

A centralized `GlobalExceptionHandler` handles application exceptions and returns structured JSON error responses.

## Testing

The application includes unit, controller and integration tests.

| Testing Type | Tool | Test Cases |
|---|---|---:|
| Service Unit Testing | JUnit 5, Mockito | 6 |
| Controller Testing | MockMvc | 7 |
| Integration Testing | Spring Boot Test | 3 |
| **Total** | | **16** |

Additional API validation and edge-case scenarios were manually verified using Postman.

### Test Scenarios

- Successful task creation.
- Retrieving all tasks.
- Retrieving a task by ID.
- Updating task status.
- Deleting a task.
- Rejecting blank and missing task titles.
- Rejecting titles exceeding 150 characters.
- Rejecting invalid task statuses.
- Handling nonexistent task IDs.
- Returning an empty list when no tasks exist.

Run all automated tests:

```bash
mvn clean test
```

## Installation and Setup

### Prerequisites

Install the following:

- Java 21 or later compatible JDK.
- Maven.
- PostgreSQL.
- IntelliJ IDEA or another Java IDE.
- Postman (optional, for API testing).

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/task-management-api.git
```

Navigate to the project:

```bash
cd task-management-api
```

### Step 2: Create PostgreSQL Database

Create a database named:

```sql
CREATE DATABASE task_management_db;
```

### Step 3: Configure Environment Variables

Configure the following environment variables in your development environment:

```text
DB_URL=jdbc:postgresql://localhost:5432/task_management_db
DB_USERNAME=postgres
DB_PASSWORD=your_postgresql_password
```

Make sure your `application.properties` references these environment variables.

### Step 4: Build the Application

```bash
mvn clean install
```

### Step 5: Run the Application

```bash
mvn spring-boot:run
```

The application starts at:

```text
http://localhost:8080
```

You can now test the API using Postman.

## Future Enhancements

- Add user authentication and authorization.
- Implement task priorities and due dates.
- Add pagination and sorting.
- Introduce task search and filtering.
- Develop a React-based frontend.
- Deploy the application to a cloud platform.

## Learning Outcomes

Through this project, I gained practical experience in:

- Developing RESTful APIs using Spring Boot.
- Implementing layered backend architecture.
- Performing database operations using Spring Data JPA.
- Integrating Spring Boot with PostgreSQL.
- Implementing request validation and exception handling.
- Writing unit, controller and integration tests.
- Testing REST APIs using Postman.
- Managing source code using Git and GitHub.

## Author

**K JAGANNATH SUBUDHI**

Java | Spring Boot | PostgreSQL | Backend Development

---

*Developed as a backend development project to demonstrate REST API design, database integration, validation and automated testing.*
