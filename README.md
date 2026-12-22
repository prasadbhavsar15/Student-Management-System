# Student Management System

A console-based Java application for managing student records through JDBC and Oracle Database. It supports creating, viewing, searching, updating, and deleting student records.

## Features

- Add, update, delete, and search student records
- List all students
- Use JDBC `PreparedStatement` and `ResultSet` for database operations

## Technology Stack

- Java and JDBC
- Oracle Database / Oracle SQL
- Eclipse or another Java IDE

## Database Setup

Create the table in your Oracle schema:

```sql
CREATE TABLE StudentManagementSystemStudent (
    STUDENT_ID   NUMBER(5) PRIMARY KEY,
    STUDENT_NAME VARCHAR2(50) NOT NULL,
    EMAIL        VARCHAR2(100) UNIQUE,
    PHONE        VARCHAR2(15),
    GENDER       VARCHAR2(7),
    DOB          DATE
);
```

Add an Oracle JDBC driver compatible with your JDK to the project. Set your local JDBC URL, username, and password in `student_Management_System/src/student_Management_System/DBConnection.java`. Do not commit real credentials.

## Run an Example

1. Clone the repository:
   ```bash
   git clone https://github.com/prasadbhavsar15/Student-Management-System.git
   ```
2. Import `student_Management_System/` into Eclipse as an existing Java project.
3. Configure the database and JDBC driver as described above.
4. Run `student_Management_System/src/student_Management_System/Main.java`.

This is a learning project; validate inputs and database configuration before using it with real data.
