Employee Performance Management – REST API (Spring Boot)

A Spring Boot based REST API to fetch and filter employee performance data.
This project is built as part of a Senior Full-Stack Engineer assignment and follows clean architecture, industry best practices, and production-grade conventions.

✅ Objectives

The API supports:

🔹 1️⃣ Get Employees with Filters

Endpoint:

GET /api/employees


Supports filters:

Performance score for a specific review_date

Department filter

multiple values

contains match (not exact)

Project filter

multiple values

contains match

✔ Works with individual filters
✔ Works with combinations
✔ Returns only matching employees

🔹 2️⃣ Get Detailed Employee Information

Endpoint:

GET /api/employees/{id}


Returns:

Employee basic info

Department

Assigned projects

Last 3 performance reviews (sorted latest first)

If employee does not exist → returns clean JSON 404.

🏗️ Tech Stack

Java 17+

Spring Boot 3.x

Spring Data JPA

H2 In-Memory Database

Hibernate Specifications

Lombok (optional)

Maven

📂 Project Structure
controller/
service/
service/impl/
repository/
entity/
dto/
specification/
exception/

▶️ Run the Project
1️⃣ Clone & Open
git clone <repo-url>
cd employee-management

2️⃣ Run
mvn spring-boot:run


(or run from VS Code / IntelliJ)

🗄️ Database

The project uses an in-memory H2 DB.

H2 Console
http://localhost:8080/h2-console


Use:

JDBC URL: jdbc:h2:mem:testdb
User: sa
Password: (blank)


Seed data auto loads via data.sql.

🔎 API Endpoints & Testing
✔ Get Employees (Filter API)
GET /api/employees

Department Contains Filter
/api/employees?departments=IT
/api/employees?departments=IT,Human

Project Contains Filter
/api/employees?projects=Alpha
/api/employees?projects=Alpha,Payment

Performance Score + Review Date
/api/employees?score=5&reviewDate=2024-06-01

Combined Filters
/api/employees?departments=IT&projects=Alpha&score=5&reviewDate=2024-06-01

✔ Get Employee Details
GET /api/employees/1

Example Response
{
  "id": 1,
  "name": "John Doe",
  "email": "john@company.com",
  "department": "IT",
  "projects": ["Project Alpha", "Payment Platform"],
  "last3Reviews": [
    {
      "reviewDate": "2024-06-01",
      "score": 5,
      "comments": "Excellent"
    },
    {
      "reviewDate": "2024-01-01",
      "score": 4,
      "comments": "Good"
    }
  ]
}

Invalid ID Example
GET /api/employees/999


Response:

{
  "status": 404,
  "error": "Resource Not Found",
  "message": "Employee not found with id: 999"
}