# SmartSplit — Expense Sharing (Backend)

**Tech:** Java, Spring Boot, Spring Security (JWT), Spring Data JPA, MySQL, Swagger / OpenAPI

---

## 🚀 Quick Start (Local Setup)

### 1️⃣ Copy Example Config
Copy the file below into your real application config:

application.properties.example → src/main/resources/application.properties

sql
Copy code

### 2️⃣ Fill Required Values
Open `application.properties` and update:

- MySQL credentials
- JWT secret
- Razorpay test keys (if using payment flow)

### 3️⃣ Create Local Database
Start MySQL and create the database:
```sql
CREATE DATABASE smartsplit;
4️⃣ Build & Run the Backend
bash
Copy code
mvn clean package
mvn spring-boot:run
5️⃣ Open Swagger for API Testing
bash
Copy code
http://localhost:8080/swagger-ui/index.html
📌 Features Implemented
User registration + login using JWT authentication

Protected routes for expense creation

Clean DTO → Service → Repository layered architecture

MySQL integration via Spring Data JPA

API documentation using Swagger (OpenAPI 3)

Validation + global exception handling

Secure and maintainable backend design

📁 Project Structure (Overview)
bash
Copy code
src/main/java/com/smartsplit/
 ├── config/        # Security, Swagger, JWT config
 ├── controller/    # REST controllers
 ├── dto/           # Request/Response DTOs
 ├── entity/        # Database entities
 ├── repository/    # Spring Data JPA repositories
 └── service/       # Business logic layer
⚠️ Important Note About Secrets
This repository includes an example config:

matlab
Copy code
application.properties.example
Your REAL secrets (application.properties) are ignored by Git and must not be committed.

📝 Tech Stack
Java 17+

Spring Boot

Spring Security (JWT)

Spring Data JPA / Hibernate

MySQL

Swagger / OpenAPI

Maven


🎯 Summary
SmartSplit is a production-style backend project demonstrating JWT authentication, secure API design, MySQL integration, and clean architecture — perfect for resume/portfolio use.

yaml
Copy code

---

# 🎉 Done  
Just paste the entire block above into your `README.md` exactly.

If you want, I can also:
✔ Generate a **more professional README**  
✔ Add badges (build passing, Java version, etc.)  
✔ Add a proper **project banner graphic**  
✔ Help you upload screenshots into GitHub  

Just tell me!