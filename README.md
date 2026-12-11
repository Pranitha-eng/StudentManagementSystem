
# Student Management System

## About the Project
The Student Management System is a Java-based desktop application developed to manage student records efficiently. It uses Java Swing for the graphical user interface, JDBC for database connectivity, and MySQL for storing student information.

## Technologies Used
- Java
- Java Swing
- JDBC
- MySQL
- VS Code

## Features
- Add new student details
- View all student records
- Search students by ID
- Update student information

## Project Structure
```text
StudentManagementSystem/
├── .vscode/
├── lib/
│   └── mysql-connector-j-26.10.0.jar
└── src/
    ├── DBConnection.java
    ├── Main.java
    ├── Student.java
    ├── StudentDAO.java
    └── StudentGUI.java
```

## Database
Database name: `student_management`

Table name: `students`

The application uses MySQL to store student details.

## How to Run
1. Install Java JDK.
2. Install MySQL Server.
3. Create the `student_management` database and required `students` table.
4. Add MySQL Connector/J to the project.
5. Configure your database connection.
6. Run `Main.java` or `StudentGUI.java`, depending on the application entry point.

## Author
Pranitha Gona
