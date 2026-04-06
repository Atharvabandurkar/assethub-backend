# AssetHub Backend

Backend service for **AssetHub** – a system for asset tracking, lost & found management, warehouse organization, and claim processing.

---

## 🚀 Tech Stack

* Java 21+
* Spring Boot 3
* MySQL
* Maven

---

## 📂 Project Structure

backend/
├── src/
│   ├── main/
│   │   ├── java/com/assethub/backend/
│   │   │   ├── BackendApplication.java
│   │   │   └── HelloController.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── mvnw
└── mvnw.cmd

---

## ⚙️ Setup & Installation

### 1. Clone the repository

git clone https://github.com/YOUR_USERNAME/assethub-backend.git
cd assethub-backend

---

### 2. Configure MySQL

Make sure MySQL is running and create the database:

CREATE DATABASE assethub;

---

### 3. Configure application.properties

Path:
src/main/resources/application.properties

Configuration:

spring.application.name=backend

spring.datasource.url=jdbc:mysql://localhost:3306/assethub
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

---

### 4. Run the application

./mvnw spring-boot:run

---

## 🌐 Running Server

Once started, the backend runs at:

http://localhost:8080

---

## 🧪 Test API

Endpoint:
GET /

Response:
Backend is working 🚀

---

## ✅ What is Completed

* Spring Boot project setup (Maven)
* MySQL integration
* Database connection configured
* Backend server running on port 8080
* Basic API endpoint created (HelloController)
* Git repository initialized and pushed to GitHub

---

## 🔜 Next Steps

* Create Asset entity
* Build REST APIs (/api/assets)
* Implement CRUD operations
* Connect with React frontend
* Add authentication (JWT)

---

## 📌 Notes

* Ensure MySQL is running before starting backend
* Use correct database credentials
* Do not expose sensitive data (like passwords) in public repositories

---

## 👨‍💻 Author

Atharva Bandurkar
