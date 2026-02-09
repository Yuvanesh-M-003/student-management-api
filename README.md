# Spring Boot Student API

A simple Spring Boot REST API that allows retrieving and updating student information using Spring Data JPA and a locally hosted database.

## Features
- Create and update student records
- Fetch student details via REST endpoints
- Uses Spring Boot and Spring Data JPA
- Connected to a local database (configured via application.properties)

## Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL / H2 (based on configuration)
- Maven

## API Endpoints (Sample)
- GET /students
- GET /students/{id}
- PUT /students/{id}

## How to Run
1. Clone the repository
2. Configure database properties in `application.properties`
3. Run the application using:
4. Access APIs via Postman or browser

## Learning Outcome
- Built REST APIs using Spring Boot
- Integrated JPA with a relational database
- Practiced CRUD operations and clean project structure
