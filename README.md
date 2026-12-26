<div align="center">

![Student Database Management System](https://capsule-render.vercel.app/api?type=waving&color=0:141e30,50:243b55,100:517fa4&height=210&section=header&text=Student%20Database&fontSize=46&fontColor=ffffff&fontAlignY=36&desc=Simple%20records.%20Organized%20management.&descAlignY=58&descSize=17)

### A desktop application for managing student records.

Add, search, update, and delete student information through a Java Swing interface connected to Oracle Database using JDBC.

![Java](https://img.shields.io/badge/Java-Swing-orange?logo=openjdk&logoColor=white)
![Database](https://img.shields.io/badge/Database-Oracle-F80000?logo=oracle&logoColor=white)
![Connectivity](https://img.shields.io/badge/Connectivity-JDBC-2563eb)
![IDE](https://img.shields.io/badge/IDE-NetBeans-1f6feb)

</div>

---

## ✨ Features

| Feature | What it does |
| --- | --- |
| Add student | Create a student record. |
| Search student | Find an existing record. |
| Update student | Edit saved student details. |
| Delete student | Remove a student record. |
| Clear fields | Reset the form for a fresh entry. |
| Input validation | Validate entered information. |

## 🔄 Workflow

```mermaid
flowchart TD
 A[Open application] --> B[Enter student details]
 B --> C{Choose operation}
 C -->|Add| D[Insert student]
 C -->|Search| E[Find student]
 C -->|Update| F[Modify student]
 C -->|Delete| G[Remove student]
 D --> H[(Oracle Database)]
 E --> H
 F --> H
 G --> H
```

## 🧰 Tech stack

- **Java Swing** — graphical user interface
- **JDBC** — Java database connectivity
- **Oracle Database** — student record storage
- **NetBeans IDE** — recommended development environment

## 🗄️ Database setup

Create the student table in Oracle Database:

```sql
CREATE TABLE STUDENTS (
    ID   NUMBER PRIMARY KEY,
    NAME VARCHAR2(100),
    DEPT VARCHAR2(100)
);
```

Configure the JDBC URL and credentials for your Oracle installation. Keep credentials out of source control and ensure the Oracle JDBC driver is available to the project.

## 🚀 Run locally

1. Install a compatible JDK and Oracle Database.
2. Open the project in NetBeans IDE.
3. Add/configure the Oracle JDBC driver.
4. Configure the database connection.
5. Build and run the Java Swing application.

## 👩‍💻 Author

**Kaviya Dharshini C**

<div align="center">Built with Java ☕ · Powered by Oracle</div>
