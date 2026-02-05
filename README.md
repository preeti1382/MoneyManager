# MoneyManager – Secure Expense & Transaction Management System

MoneyManager is a backend-focused financial management application built using Spring Boot.  
It is designed with clean architecture and real-world backend development practices in mind.

The application enables secure management of users, parties, and financial transactions with proper authentication and authorization.

---

## Features

- Secure authentication and authorization using Spring Security
- User management with protected APIs
- Party management for entities involved in transactions
- Transaction management for credit and debit entries
- Clean layered architecture (Controller, Service, Repository)
- Proper entity relationships and separation of concerns

---

## Tech Stack

- Java
- Spring Boot
- Spring Security
- Spring Data JPA (Hibernate)
- RESTful APIs
- SQL Database
- Maven

---

## Architecture Overview

The application follows a layered architecture:

Controller Layer  
↓  
Service Layer  
↓  
Repository Layer  
↓  
Database  

- Controllers handle HTTP requests and responses
- Services contain business logic
- Repositories interact with the database
- Entities are designed with clear relationships

---

## Security Design

- Authentication implemented using Spring Security
- Role-based access control for secured endpoints
- Unauthorized access restricted at controller level
- Architecture allows easy extension to JWT or OAuth

---

## AI-Assisted Development

AI tools were actively used during the development of this project to improve productivity and learning, including:

- Designing clean architecture and service boundaries
- Improving code quality and refactoring approaches
- Debugging issues and understanding error scenarios
- Learning best practices followed by senior backend engineers

AI was used as a **development assistant**, while all design decisions, implementations, and validations were performed by the developer.

---


## Key Learnings

- Designing REST APIs using proper domain modeling
- Implementing authentication and authorization correctly
- Structuring Spring Boot applications for scalability
- Applying real-world backend design principles

---

## Future Enhancements

- JWT-based authentication and refresh tokens
- Expense categories and analytics
- Monthly and yearly financial reports
- API documentation using Swagger / OpenAPI
- Dockerized deployment

---

## Author

Preeti Harjani  
Software Engineer
