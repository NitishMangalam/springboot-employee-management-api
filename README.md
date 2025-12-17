# Spring Boot Employee Management REST API

A simple Spring Boot REST API project to manage employees with CRUD operations,
validation, and global exception handling.

## Features
- Create, Read, Update, Delete (CRUD) Employee
- DTO-based request handling
- Input validation using Jakarta Validation
- Global exception handling
- Clean layered architecture
- In-memory H2 database
- Tested using Postman

## Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- H2 Database
- Maven

## API Endpoints

### Create Employee
POST /employees

Request Body:
{
"name": "Nitish Mangalam",
"email": "nitish@gmail.com",
"department": "IT",
"salary": 45000
}

### Get All Employees
GET /employees

### Get Employee by ID
GET /employees/{id}

### Update Employee
PUT /employees/{id}

### Delete Employee
DELETE /employees/{id}

## Validation & Error Handling
- Missing or invalid fields return meaningful validation messages
- Custom exception handling using @RestControllerAdvice

Example validation response:
{
"name": "Name is mandatory"
}

## How to Run the Project
1. Clone the repository
2. Open the project in IntelliJ IDEA
3. Run the Spring Boot application
4. Test APIs using Postman

## Notes
- Uses H2 in-memory database for simplicity
- Can be easily switched to MySQL with minimal configuration changes
