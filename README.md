# 📘 User Registration System

**Java Swing + Oracle Database**

A simple and interactive **desktop-based Registration System** built
using **Java Swing**. Users can enter their details like username, phone
number, gender, and password, and the system securely stores the data in
an **Oracle Database** using JDBC.

## 🚀 Features

-   Clean and user-friendly GUI
-   Validation for all input fields
-   Real-time success/error popups
-   Oracle DB connectivity via JDBC
-   Password match verification
-   Beginner-friendly code structure

## 🛠️ Tech Stack

-   Java
-   Java Swing
-   Oracle Database
-   JDBC
-   javax.swing, java.sql

## 📂 Project Structure

    RegistrationForm/
    │
    ├── src/
    │   └── RegistrationForm.java
    │
    └── README.md

## ⚙️ How to Run

### 1. Prerequisites

-   JDK 8+
-   Oracle Database
-   Oracle JDBC Driver (ojdbc14.jar)
-   Java IDE (NetBeans / IntelliJ / Eclipse)

### 2. Database Setup

    CREATE TABLE users (
      username VARCHAR2(30),
      phone VARCHAR2(15),
      gender VARCHAR2(10),
      password VARCHAR2(30)
    );

### 3. Configure Database

Update in RegistrationForm.java:

    String url = "jdbc:oracle:thin:@localhost:1521:xe";
    String user = "YOUR_USERNAME";
    String pass = "YOUR_PASSWORD";

### 4. Run

    javac RegistrationForm.java
    java RegistrationForm

## 🔧 Tools 

Java, Swing, Oracle, JDBC

## 📝  Description

Simple Java registration system

## 👨‍💻 Author

Suraj Kumar Sahoo
