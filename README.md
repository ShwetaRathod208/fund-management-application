# Fund Management Web Application

## Project Overview

The Fund Management Web Application is a backend application developed using Spring Boot, Spring Data JPA, MySQL and Lombok.

It provides a centralized platform for managing employee funds and loan applications. Employees can apply for loans online, track loan approval status and view repayment history.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Lombok
- Maven
- REST APIs
- Postman

## Project Architecture

The application follows a layered architecture:

- **Controller:** Handles incoming HTTP requests and responses.
- **Service:** Implements business logic.
- **DAO:** Provides data access operations.
- **Repository:** Communicates with the database using Spring Data JPA.
- **Entity:** Represents database tables.
- **Exception:** Handles application errors.
- **Util:** Contains common response structures.

## Main Features

1. Employee registration and management.
2. Employee loan applications.
3. Loan approval and rejection.
4. Fund availability management.
5. Loan repayment processing.
6. Repayment and transaction history.
7. Centralized exception handling.

## Database

MySQL database: `fund_management`

Main tables:
- employee
- fund
- loan_application
- loan_repayment

## How to Run the Project

1. Clone the repository.
2. Open the project in Eclipse or another Java IDE.
3. Create a MySQL database named `fund_management`.
4. Copy `application.properties.example` to `application.properties`.
5. Configure your local MySQL username and password.
6. Update Maven dependencies.
7. Run `FundManagementApplication.java`.

## API Testing

All REST APIs can be tested using Postman.


