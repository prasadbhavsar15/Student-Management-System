# 🎓 Student Management System

A console-based **Student Management System** built using **Core Java**, **JDBC**, and **Oracle Database** to manage student records efficiently through full CRUD operations and persistent database storage.

---

## 🚀 Features
- **Add Student:** Insert new student records with personal and contact details.
- **Update Student:** Modify existing student information by Student ID.
- **Delete Student:** Remove student records safely from the database.
- **Search Student:** Retrieve specific student details using `STUDENT_ID`.
- **View All Students:** Display a formatted list of all registered students.

---

## 🛠️ Technologies Used

| Technology | Purpose |
| :--- | :--- |
| **Core Java** | Application logic and OOP architecture |
| **JDBC** | Database connectivity (`PreparedStatement`, `ResultSet`) |
| **Oracle Database** | Relational data persistence |
| **Oracle SQL** | Schema design and CRUD queries |
| **Eclipse IDE** | Development environment |

---

## 📂 Project Structure
```text
Student-Management-System/
├── src/
│   └── student_Management_System/
│       ├── Main.java            # Console menu and user input handling
│       ├── DBConnection.java    # Oracle JDBC connection setup
│       └── Student_InfoDB.java  # Database CRUD operations
└── README.md
```

---

## 🗄️ Database Setup
1. Install and start **Oracle Database**.
2. Run the following SQL script to create the student table:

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

3. Add the **Oracle JDBC Driver (`ojdbc`)** to your project Build Path.
4. Configure your local Oracle URL, username, and password in `DBConnection.java`.

---

## ▶️ How to Run
1. **Clone this repository:**
   ```bash
   git clone https://github.com
   ```
2. **Import into Eclipse IDE** as an *Existing Java Project*.
3. **Add the Oracle JDBC Driver** (`ojdbc8.jar` or `ojdbc11.jar`) to the Build Path.
4. **Update database credentials** in `src/student_Management_System/DBConnection.java`.
5. **Run `Main.java`** and follow the interactive console menu.

---

## 💡 Technical Highlights & Planned Enhancements
- **Implemented:** Modular separation between UI menu (`Main.java`), DB connection (`DBConnection.java`), and SQL execution (`Student_InfoDB.java`), using `PreparedStatement` to prevent SQL injection.
- **Next Steps:** Adding input validation for email/phone formats, CSV export, and migrating the backend to **Spring Boot REST APIs**.

---

⭐ *If you find this project helpful, feel free to star the repository!*
