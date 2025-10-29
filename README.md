# 📋 Database Menu App

![Java](https://img.shields.io/badge/Language-Java-blue)
![Database](https://img.shields.io/badge/Database-MySQL-lightgrey)
![IDE](https://img.shields.io/badge/IDE-NetBeans-orange)
![Status](https://img.shields.io/badge/Status-Complete-brightgreen)

## 📖 Overview
The **Database Menu App** is a Java console-based application built in **NetBeans** that demonstrates menu-driven interaction with a MySQL database.  
It allows users to perform **Create, Read, Update, and Delete (CRUD)** operations through a simple text-based menu system.

The project highlights **JDBC connectivity**, **modular object-oriented design**, and **data handling through SQL queries** — making it a practical example of database-driven programming in Java.

---

## 🎯 Objectives
- Establish connection between Java and MySQL using **JDBC**.  
- Provide a menu-driven interface for performing database operations.  
- Apply **Object-Oriented Programming (OOP)** principles for modular structure.  
- Demonstrate **exception handling**, **input validation**, and **query execution**.  
- Serve as a learning project for database integration with Java applications.

---

## 🧱 Project Structure
```
DatabaseMenu/
│
├── src/
│ ├── databaseconnection/
│ │ └── DatabaseConnection.java # Handles MySQL connection setup
│ ├── databasemenu/
│ │ └── DatabaseMenu.java # Main class with menu loop
│ ├── menuoption/
│ │ └── MenuOption.java # Contains logic for CRUD operations
│ ├── queryexecution/
│ │ └── QueryExecution.java # Executes SQL queries and returns results
│ └── Utilities/
│ └── InputUtilities.java # Manages user input and validation
│
├── build.xml # Ant build configuration
├── manifest.mf # Java manifest file
├── nbproject/ # NetBeans project configuration
└── .gitignore # Excludes build and IDE-specific files
```
---

## ⚙️ How to Run

1. **Open in NetBeans**  
   - Go to *File → Open Project*  
   - Select the `DatabaseMenu` folder  

2. **Set Up the Database**  
   - Open **MySQL Workbench** (or your preferred client).  
   - Create a database (example: `menu_db`).  
   - Update the connection details in `DatabaseConnection.java`:
     ```java
     Connection con = DriverManager.getConnection(
         "jdbc:mysql://localhost:3306/menu_db", "root", "yourpassword");
     ```

3. **Run the Application**
   - Press **F6** or click **Run Project** in NetBeans.  
   - The console menu will appear with options to:
     - Add data  
     - View records  
     - Update records  
     - Delete records  
     - Exit the program  

---

## 🧰 Tools & Technologies
| Tool / Technology | Purpose |
|--------------------|----------|
| **Java (JDK 17+)** | Programming language |
| **MySQL** | Database management |
| **JDBC** | Database connectivity |
| **NetBeans** | Integrated development environment |
| **Ant** | Build automation tool |

---

## 🧠 Key Learnings
- Established JDBC connection between Java and MySQL.  
- Implemented CRUD functionality with clean modular design.  
- Enhanced understanding of SQL query execution in Java.  
- Improved user input validation and exception handling logic.  

---

## 📂 Project Files
| File | Description |
|------|--------------|
| `src/` | Java source files (main logic, DB connection, utilities) |
| `.gitignore` | Prevents unnecessary build files from being pushed |
| `manifest.mf` | Project manifest file |
| `build.xml` | Ant configuration for running the app |
| `README.md` | Documentation for this project |

---

## 👩‍💻 Author
**Egshiglen Enkhbayar**  
📍 Dublin, Ireland  
🔗 [GitHub](https://github.com/egshiglen-henny) | [LinkedIn](https://linkedin.com/in/egshiglene)

