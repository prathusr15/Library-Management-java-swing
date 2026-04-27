# 📚 Library Management System (Java Swing + JDBC + MySQL)

## 📌 Overview

This project is a desktop-based **Library Management System** developed using **Java Swing** for the user interface, **JDBC** for database connectivity, and **MySQL** as the backend database.

It allows efficient management of students, books, and transactions such as issuing and returning books with proper tracking of dates.

---

## 🚀 Features

* 👤 Add Students
* 📖 Add Books
* 📤 Issue Books to Students
* 📥 Return Books
* 📅 Automatic Issue Date & Return Date tracking
* 🔍 View all transaction records
* ❌ Prevent issuing already issued books
* 🔄 Automatic UI refresh after each operation

---

## 🛠️ Technologies Used

* Java (Swing for GUI)
* JDBC (Java Database Connectivity)
* MySQL Database

---

## 📁 Project Structure

```
DBConnection.java   → Database connection  
Dashboard.java      → Main dashboard UI  
AddStudent.java     → Add student details  
AddBook.java        → Add book details  
IssueBook.java      → Issue books  
ReturnBook.java     → Return books  
ViewRecords.java    → View all transactions  
Main.java           → Entry point  
```

---

## 🗄️ Database Setup

```sql
CREATE DATABASE library_management_db;
USE library_management_db;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100)
);

CREATE TABLE books (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    author VARCHAR(100),
    status VARCHAR(20)
);

CREATE TABLE transactions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    book_id INT,
    issue_date DATE,
    return_date DATE,
    status VARCHAR(20),
    FOREIGN KEY (student_id) REFERENCES students(id),
    FOREIGN KEY (book_id) REFERENCES books(id)
);
```

---

## ▶️ How to Run

1. Install MySQL Server
2. Create database using the above SQL commands
3. Add **MySQL Connector/J** to your Java project
4. Update database credentials in `DBConnection.java`
5. Run `Main.java`

---

## 💾 Backup & Restore

### Export Database

```
mysqldump -u root -p library_management_db > library_db.sql
```

### Import Database

```
mysql -u root -p library_management_db < library_db.sql
```

---

## ⚠️ Important Notes

* Ensure MySQL server is running before executing the program
* Default username: `root`
* Update password in the code accordingly
* Do not use Java module system unless configured properly

---

## 🎯 Future Enhancements

* 💰 Fine calculation for late returns
* 📊 JTable UI for better interface
* 🔐 Login authentication system
* 📅 Advanced search & filtering

---

## 👨‍💻 Author

Library Management System Project
(Java Swing + JDBC + MySQL)
