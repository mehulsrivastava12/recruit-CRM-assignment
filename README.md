Employee Performance Management – REST

API
Project Overview
This Spring Boot REST API application allows retrieval and filtering of employee performance data.
It was built as part of a Senior Full■Stack Engineer assignment and follows a clean layered
architecture, industry standards and production■ready coding practices.

Features
1. Get Employees with Filters
Endpoint: GET /api/employees
Supported Filters
  • Performance score for a specific review date
  • Department filter — supports multiple values and partial (contains) match
  • Project filter — supports multiple values and partial (contains) match
  • Filters can be used individually or combined together

2. Get Employee Details by ID
Endpoint: GET /api/employees/{id}
  • Basic employee information
  • Department details
  • Assigned projects
  • Last three performance reviews (latest first)
  • Returns structured 404 JSON for invalid employee ID

Technology Stack
• Java 17+
• Spring Boot 3.x
• Spring Data JPA
• H2 Database
• Hibernate Specifications
• Maven

Running the Application
• Run using command: mvn spring-boot:run
• Application will start at: http://localhost:8080
• H2 Console: http://localhost:8080/h2-console
• JDBC URL: jdbc:h2:mem:testdb | Username: sa | Password: (blank)

API Testing Guide
Employee Filter API Examples
  • GET /api/employees
  • GET /api/employees?departments=IT
  • GET /api/employees?departments=IT,Human
  • GET /api/employees?projects=Alpha
  • GET /api/employees?projects=Alpha,Payment
  • GET /api/employees?score=5&reviewDate;=2024-06-01
  • GET /api/employees?departments=IT&projects;=Alpha&score;=5&reviewDate;=2024-06-01
