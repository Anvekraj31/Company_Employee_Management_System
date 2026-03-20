# 🚀 Comapny Employee Management System (Java Console Application)

## 📌 Project Overview

This project is a **Java console-based application** developed using **Core Java and Object-Oriented Programming (OOP)** concepts.

It simulates an **internal employee management system** for a company, providing **role-based access** to different users such as:

* Employee
* Manager
* HR
* Team Leader

The system ensures that each role has **specific permissions and functionalities**, similar to a real-world enterprise environment.

---

## 🏢 Company Context

This application is designed for **Virtusa**, a global IT services company, to demonstrate how internal systems can manage employees efficiently.

---

## 🎯 Key Features

### 🔐 Role-Based Access System

* Users log in using unique IDs:

  * **Employee** → VE***
  * **Manager** → VM***
  * **HR** → VH***
  * **Team Leader** → VT***

* Based on the ID, the system automatically:

  * Identifies the role
  * Displays relevant data
  * Restricts access to authorized features only

---

## 👨‍💻 Functionalities

### 👤 Employee

* View personal details:

  * Name, Email, Contact
  * Current Project
  * Assigned Team Leader
* 🔒 Read-only access (no updates allowed)

---

### 👔 Manager

* View profile details
* Perform management operations:

  * Add Employee
  * Remove Employee
  * Give Hike to Employee
  * View next employee eligible for hike
  * View employee work progress
  * View number of completed projects

---

### 🧑‍💼 HR

* View profile details
* Access HR-specific data:

  * Next client meeting date
  * Number of scheduled meetings

---

### 👨‍👩‍👧 Team Leader

* View:

  * Current and previous projects
  * Team members and their IDs
* Access:

  * Next project to be assigned

---

## 🧠 OOP Concepts Used

This project strictly follows **Object-Oriented Programming principles**:

* **Encapsulation**

  * Private variables with getters/setters

* **Inheritance**

  * Manager, HR, TeamLeader extend Employee class

* **Polymorphism**

  * Method overriding (`displayDetails()`)

* **Abstraction**

  * Logical separation of responsibilities across classes

---

## 🛠️ Technologies Used

* Java (Core Java)
* OOP Concepts
* ArrayList (Data Storage)
* Scanner (User Input)

---

## 📂 Project Structure

```
Employee.java
 ├── Employee Class
 ├── Manager Class (extends Employee)
 ├── HR Class (extends Employee)
 ├── TeamLeader Class (extends Employee)
 └── Main Method (Entry Point)
```

---

## ▶️ How to Run

1. Open the project in VS Code / IntelliJ
2. Compile the program:

   ```bash
   javac Employee.java
   ```
3. Run the program:

   ```bash
   java Employee
   ```

---

## 🔑 Sample Login IDs

| Role       | ID    |
| ---------- | ----- |
| Employee   | VE101 |
| Employee   | VE102 |
| Manager    | VM201 |
| HR         | VH301 |
| TeamLeader | VT401 |

---

## 📸 Sample Flow

1. Application starts with:

   ```
   Welcome to Virtusa Employee Management System
   ```
2. User enters ID
3. System identifies role
4. Displays role-specific menu
5. User performs actions or logs out

---

## ⚠️ Validations Implemented

* Invalid ID handling
* Role-based restrictions
* Duplicate employee prevention
* Input format validation

---

## 💡 Future Enhancements

* Database integration (MySQL)
* GUI using JavaFX / Swing
* Web version using Spring Boot
* Authentication system with passwords
* Real-time project tracking

---

## 🙌 Conclusion

This project demonstrates a **real-world enterprise use case** using only Core Java. It highlights strong understanding of:

* OOP principles
* Role-based system design
* Modular programming

---

## 👤 Author

**Anvek G**
Aspiring Java Developer 🚀

---
