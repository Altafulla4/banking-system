# 💳 Online Banking System (Spring Boot)

## 🚀 Project Overview

The **Online Banking System** is a backend web application built using **Spring Boot** that provides RESTful APIs for managing bank accounts and transactions. It demonstrates core backend development concepts such as layered architecture, database integration, and API design.

---

## 🛠️ Tech Stack

* **Backend:** Java, Spring Boot
* **Database:** MySQL
* **ORM:** Spring Data JPA (Hibernate)
* **API Testing:** Postman
* **Build Tool:** Maven
* **Version Control:** Git & GitHub

---

## 📂 Project Structure

```
com.example.bankingsystem
│
├── controller        # Handles HTTP requests (REST APIs)
├── service           # Business logic layer
├── repository        # Database interaction (JPA)
├── entity            # Database entities (Account)
└── BankingApplication.java
```

---

## ✨ Features

* Create new bank account
* View all accounts
* Deposit money
* Withdraw money
* REST API-based architecture
* MySQL database integration

---

## 🔗 API Endpoints

### ➤ Create Account

**POST** `/api/accounts`

```json
{
  "name": "Altaf",
  "balance": 1000
}
```

---

### ➤ Get All Accounts

**GET** `/api/accounts`

---

### ➤ Deposit Money

**PUT** `/api/accounts/{id}/deposit?amount=500`

---

### ➤ Withdraw Money

**PUT** `/api/accounts/{id}/withdraw?amount=200`

---

## ⚙️ Setup & Run

### 1. Clone the repository

```
git clone https://github.com/your-username/banking-system.git
```

### 2. Configure MySQL

Create database:

```
CREATE DATABASE bankdb;
```

Update `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/bankdb
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
```

---

### 3. Run the Application

Run:

```
BankingApplication.java
```

Server starts at:

```
http://localhost:8080
```

---

## 🧪 Testing

Use **Postman** to test APIs by sending HTTP requests to the endpoints listed above.

---

## 🧠 Key Concepts Demonstrated

* Layered Architecture (Controller, Service, Repository)
* REST API Development
* Database Integration with JPA
* CRUD Operations
* Exception Handling (basic)
* MVC Design Pattern

---

## 📌 Future Enhancements

* User authentication (Spring Security + JWT)
* Transaction history module
* Role-based access control
* Docker & AWS deployment
* Frontend integration (React)

---

## 👨‍💻 Author

**Altafulla Hurkadli**

* LinkedIn: https://linkedin.com/in/altafulla-hurkadli/
* GitHub: https://github.com/Altafulla4

---

## ⭐ Contribution

Feel free to fork, contribute, and improve this project!

---
