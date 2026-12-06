Student Management System 🎓

A console-based Student Management System developed using Core Java, JDBC, and Oracle Database.

This project is created to practice Java programming, Object-Oriented Programming (OOP) concepts, database connectivity, and SQL operations.

🚀 Features

Insert student details

Update student information

Delete student records

Search student by ID

Display all student records

🛠️ Technologies Used

Technology

Purpose

Java

Application development

JDBC

Database connectivity

Oracle Database

Data storage

SQL

Database operations

Eclipse IDE

Development environment

📂 Project Structure

Student-Management-System/
│
├── src/
│   └── student_Management_System/
│       ├── Main.java
│       ├── DBConnection.java
│       └── Student_InfoDB.java
│
└── README.md

⚙️ Database Configuration

Install and configure Oracle Database.

Create the required student table.

Add the Oracle JDBC driver to the project.

Configure your database connection details locally.

Student Table

CREATE TABLE StudentManagementSystemStudent (
    STUDENT_ID NUMBER(5) PRIMARY KEY,
    STUDENT_NAME VARCHAR2(50),
    EMAIL VARCHAR2(100),
    PHONE VARCHAR2(15),
    GENDER VARCHAR2(7),
    DOB DATE
);

▶️ How to Run

Clone this repository.

Import the project into Eclipse IDE.

Configure Oracle Database connectivity.

Add the Oracle JDBC driver.

Run Main.java.

Follow the console menu to perform student operations.

🎯 Learning Objectives

Understand Core Java concepts.

Apply Object-Oriented Programming principles.

Work with JDBC and PreparedStatement.

Perform CRUD operations.

Connect Java applications with Oracle Database.

Practice SQL queries.

📌 Project Status

In Progress – Developing and improving the Student Management System by adding more functionalities.

👨‍💻 Author

Prasad Bhavsar

Java Developer | Java Full Stack Learner

⭐ If you find this project useful, feel free to explore and share your feedback.
