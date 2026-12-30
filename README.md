
# PrimeHR – Payroll & Human Resources Management

PrimeHR is an independently developed enterprise web application designed for Greek public-sector organizations.

## Key Features

- Employee and employment contract management
- Payroll calculation and processing
- Insurance contributions and deductions
- Overtime management
- Retroactive payroll processing (in development)
- User authentication and authorization
- Multi-tenant architecture

## Technology Stack

- Java 21
- Spring Boot
- Spring Security
- Vaadin
- Spring Data JPA / Hibernate
- MySQL
- Maven
- Flyway
- Git

## Application Architecture

The application follows a layered architecture:

- Presentation Layer (Vaadin Views)
- Service Layer (Business Logic)
- Repository Layer (Data Access)
- Domain Layer (JPA Entities)


## Application Screenshots

### Module Selection
![Module Selection](chooseSide.png)

### Human Resources Dashboard
![HR Dashboard](HRdesktop.png)

### Employee Management
![Employee Management](employee-management.png)

### Payroll Processing
![Payroll Processing](payroll-processing.png)


## Selected Code Samples

The following classes demonstrate the layered architecture
through the employment contract management module.

| Layer | Code Sample |
| --- | --- |
| Domain | [ContractEntity](code-samples/entities/ContractEntity.java) |
| Repository | [ContractRepository](code-samples/repositories/ContractRepository.java) |
| Service | [ContractService](code-samples/services/ContractService.java) |
| Presentation | [ContractFormDialog](code-samples/views/ContractFormDialog.java) |

These are selected excerpts from the application and are
not intended to run as a standalone project.


## Project Status

Currently under active development.

This repository serves as a portfolio containing selected
code samples, architecture documentation and screenshots.
The complete application source code remains private.

## Developer

John Sotiropoulos
