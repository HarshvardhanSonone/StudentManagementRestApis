📘 Student Management REST API

A Spring Boot–based REST API for managing student records.
The project demonstrates clean backend architecture, RESTful API design, validation, and database integration using MySQL.

🚀 Features

Create a new student

Retrieve all students

Retrieve a student by ID

Update student details

Delete a student with confirmation message

Input validation using Jakarta Validation


Clean layered architecture (Controller → Service → Repository)

-----------------------------------------------------------------------------------------------------
**🛠 Tech Stack**

Java 17+

Spring Boot 

Spring Web

Spring Data JPA

MySQL

Jakarta Validation



**PROJECT STRUCTURE**

src/main/java
└── com.studentManagement.StudentManagementRestApis
    ├── controller
    │   └── StudentController.java
    ├── service
    │   ├── StudentService.java
    │   └── impl
    │       └── StudentServiceImpl.java
    ├── repository
    │   └── StudentRepository.java
    ├── dto
    │   ├── StudentRequestDto.java
    │   └── StudentResponseDto.java
    ├── entity
    │   └── Student.java
    ├── exception
    │   ├── StudentNotFoundException.java
    │   └── GlobalExceptionHandler.java
    └── StudentManagementRestApisApplication.java


**HOW TO INSTALL**


1. clone the repo
2. run the project in IntelliJ IDE (port 8080)
3. Set config. properties for db (menstion below)
4. try to hit EP in postman as menstioned in below  

**
🗄 Database Configuration (MySQL)
1️⃣ Create Database
CREATE DATABASE student_db;**


**properties for connection**

spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


Postman testing for end points 

| Method | Endpoint             | Description          |
| ------ | -------------------- | -------------------- |
| POST   | `/api/students`      | Create a new student |
| GET    | `/api/students`      | Get all students     |
| GET    | `/api/students/{id}` | Get student by ID    |
| PUT    | `/api/students/{id}` | Update student       |
| DELETE | `/api/students/{id}` | Delete student       |


