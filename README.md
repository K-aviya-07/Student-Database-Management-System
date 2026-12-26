<div align="center">

<img src="docs/images/app-icon.svg" width="104" alt="Student Database app icon" />

# Student Database Management System

### Student information, organized in one desktop workspace.

A Java Swing application for creating, finding, editing and deleting student records through a JDBC connection to Oracle Database.

![Java](https://img.shields.io/badge/Java-Swing-orange?logo=openjdk&logoColor=white)
![Database](https://img.shields.io/badge/Database-Oracle-F80000?logo=oracle&logoColor=white)
![Connectivity](https://img.shields.io/badge/Connectivity-JDBC-2563eb)
![IDE](https://img.shields.io/badge/IDE-NetBeans-1f6feb)

</div>

![Student Database feature showcase — designed illustration, not a live application screenshot](docs/images/readme-showcase.svg)

<p align="center"><sub>Product illustration based on the student form and database operations implemented in this repository.</sub></p>

---

## ✨ Core features

| Feature | Description |
| --- | --- |
| **Add student** | Insert a student record with ID, name and department. |
| **Search student** | Find a record using the student ID. |
| **Update student** | Modify a student's name and department. |
| **Delete student** | Remove a record using its ID. |
| **Input validation** | Check required fields and ensure the ID is numeric. |
| **Clear form** | Reset the fields for the next operation. |
| **Oracle connectivity** | Execute database operations through JDBC prepared statements. |

## 🔄 Typical workflow

1. Start the application and connect to the configured Oracle database.
2. Enter a student ID, name and department.
3. Choose **Add** to insert a record.
4. Enter an ID and choose **Search** to find an existing student.
5. Edit the details and choose **Update**, or choose **Delete** to remove the record.
6. Use **Clear** to reset the form.

## 🧰 Technology

- **Java** — application logic
- **Java Swing** — desktop graphical interface
- **JDBC** — database connectivity
- **Oracle Database** — student record storage
- **PreparedStatement** — parameterized SQL operations
- **NetBeans IDE** — recommended development environment

## 🗄️ Database setup

Create the table expected by the application:

```sql
CREATE TABLE STUDENTS (
    ID   NUMBER PRIMARY KEY,
    NAME VARCHAR2(100),
    DEPT VARCHAR2(100)
);
```

### Configure credentials safely

Database credentials are **not stored in the Java source code**. `DBConnection.java` reads these environment variables:

- `STUDENT_DB_URL` — defaults to `jdbc:oracle:thin:@localhost:1521:XE`
- `STUDENT_DB_USERNAME` — your Oracle username
- `STUDENT_DB_PASSWORD` — your Oracle password

On Windows PowerShell, set them for the current terminal before launching NetBeans from that terminal:

```powershell
$env:STUDENT_DB_URL = "jdbc:oracle:thin:@localhost:1521:XE"
$env:STUDENT_DB_USERNAME = "your_oracle_username"
$env:STUDENT_DB_PASSWORD = "your_local_password"
```

Alternatively, configure the same variables in your IDE's Run Configuration. Replace the example values with your own local database credentials. Never commit a real `.env` file or password.

The repository includes `.env.example` as a template only; Java does not automatically load that file.

## 🚀 Run locally

1. Install a compatible JDK and Oracle Database.
2. Clone this repository:

   ```bash
   git clone https://github.com/K-aviya-07/Student-Database-Management-System.git
   ```

3. Open the project in NetBeans.
4. Add the Oracle JDBC driver to the project libraries.
5. Set the three environment variables above.
6. Create the `STUDENTS` table.
7. Build and run `studentdbms.MainFrame`.

## 🔐 Credential safety

The current source code does not contain a hardcoded database username or password. Database credentials are read from local environment variables, and the example configuration contains placeholders only. The previously exposed Oracle password has been rotated; never reuse it. Please note that the earlier value may still exist in older Git commits and existing clones because repository history has not been rewritten. Treat historical copies as sensitive and do not share or reuse the old credential.

## 📁 Project structure

```text
.
├── src/studentdbms/
│   ├── DBConnection.java
│   ├── MainFrame.java
│   └── Student.java
├── docs/images/
│   ├── app-icon.svg
│   └── readme-showcase.svg
├── .env.example
├── .gitignore
└── README.md
```

## 👩‍💻 Author

**Kaviya Dharshini C**

<div align="center">Built with Java ☕ and Oracle Database</div>
