# 🚀 Service Request Management System

A **Spring Boot backend application** that simulates a real-world **IT support / service request (ticketing) system**, where users can raise issues and track service requests.

---

## 🧩 Overview

This project is designed to represent how companies manage internal or customer service requests.

- 👤 **Users** represent employees or customers  
- 🎫 **Service Requests** represent issues like internet problems, system failures, etc.  
- 📊 Each request is linked to the user who raised it and stored securely in the database  

The focus of this project is on **backend architecture, database relationships, and REST APIs**.

---

## ✨ Key Features

- 👥 Create users
- 📝 Raise service requests for users
- 🔗 One-to-Many relationship between User and Service Request
- 🟢 Default request status set to **OPEN**
- 🕒 Automatic timestamp for request creation
- 🗄️ Persistent data storage using MySQL
- 🔌 REST APIs tested using Postman

---

## 🛠️ Technologies Used

- ☕ **Java**
- 🌱 **Spring Boot**
- 🧬 **Spring Data JPA (Hibernate)**
- 🗄️ **MySQL**
- 📦 **Maven**
- 🧪 **Postman**

---

## 🧱 Project Architecture

The project follows a **layered architecture** for clean separation of concerns:

- 🎯 **Controller Layer** – Handles HTTP requests and responses  
- 🧠 **Service Layer** – Contains business logic  
- 🗃️ **Repository Layer** – Handles database operations  
- 🧩 **Model Layer** – Entity classes mapped to database tables  

---

## 🗄️ Database Design

- **User Table**
  - Stores user details such as name, email, role
- **Service Request Table**
  - Stores request details like title, description, status, and timestamp
- **Relationship**
  - One User ➝ Many Service Requests (Foreign Key mapping)

---

## 🌍 Real-World Use Case

This application is similar to real systems such as:
- 🧰 Company IT Support portals  
- 🎟️ Ticketing systems like ServiceNow or Freshdesk (basic level)  

It demonstrates how backend systems manage users, issues, and data consistency.

---

## ▶️ How to Run the Project

1. 🗄️ Create a MySQL database  
2. ⚙️ Update database credentials in `application.properties`  
3. ▶️ Run the Spring Boot application  
4. 🧪 Test APIs using Postman  

---

## 📌 Learning Outcome

Through this project, I gained hands-on experience with:
- Backend application development
- REST API design
- Database relationships
- Spring Boot project structure
- Debugging and testing APIs

---

⭐ *This project focuses on building a strong backend foundation and can be extended further with features like request closure, admin assignment, or a frontend UI.*
