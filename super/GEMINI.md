# Super Project

## Project Overview
This is a Spring Boot application designed as a retail testing system. It utilizes modern Java features and a robust set of libraries for data management, security, and API documentation.

*   **Main Technologies:**
    *   **Java 21:** Modern Java features and performance.
    *   **Spring Boot 4.0.6:** Core framework for application development.
    *   **Spring Data JPA:** For database interactions and object-relational mapping.
    *   **Spring Security:** Comprehensive security and authentication support.
    *   **Spring Web MVC:** For building RESTful web services.
    *   **PostgreSQL:** Relational database for data persistence.
    *   **Lombok:** To reduce boilerplate code (getters, setters, etc.).
    *   **SpringDoc OpenAPI (Swagger):** Automated API documentation generation.
    *   **JUnit 5 & Spring Boot Test:** For unit and integration testing.

## Getting Started

### Prerequisites
*   Java 21 or higher
*   Maven 3.x
*   PostgreSQL database

### Building the Project
To compile and package the application:
```bash
./mvnw clean package
```

### Running the Project
To run the application locally:
```bash
./mvnw spring-boot:run
```
The application will be accessible at http://localhost:8080 (default Spring Boot port).

### Running Tests
To execute the test suite:
```bash
./mvnw test
```

## Project Structure & Conventions
*   **Package Name:** Although the pom.xml uses com.fatesg.eng6.testes.retail, the actual source code is located in com.example.demo due to initial setup constraints (as noted in HELP.md).
*   **Database Configuration:** Update src/main/resources/application.properties with your PostgreSQL credentials (URL, username, password) before running the application.
*   **Lombok:** Ensure your IDE has the Lombok plugin installed and annotation processing enabled.
*   **API Documentation:** Once the application is running, Swagger UI is typically available at /swagger-ui/index.html.

## Development Guidelines
*   **Testing:** New features should include corresponding unit or integration tests in src/test/java.
*   **Coding Style:** Follow standard Java and Spring Boot best practices. Use Lombok to keep entity and DTO classes concise.
*   **Commits:** Follow the teams version control guidelines (e.g., clear and descriptive commit messages).
