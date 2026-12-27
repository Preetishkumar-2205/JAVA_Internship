# Java Internship: Codomax Digital Solutions

Java Programming virtual internship projects by **Preetish Kumar N**.
Each module builds on the one before it, from basic Java to a Spring Boot backend.

| Module | Topic | Project | Files |
|---|---|---|---|
| 1 | Java Fundamentals | Console programs | [Fundamentals.java](Fundamentals.java) |
| 2 | Methods, Collections and Exceptions | Student Management System | [StudentManagementSystem.java](StudentManagementSystem.java) |
| 3 | Object-Oriented Programming | Banking Management System | [BankingSystem.java](BankingSystem.java), [Design.md](Design.md) |
| 4 | Java and MySQL (JDBC) | Student database app | [StudentDB.java](StudentDB.java), [schema.sql](schema.sql) |
| 5 | Java Web and REST API | User management API (Spring Boot) | [Module_5/userapi/userapi](Module_5/userapi/userapi) |
| 6 | Capstone | E-commerce backend (Spring Boot) | [ecommerce](ecommerce) |

## Module 1: Java Fundamentals
**File:** `Fundamentals.java`

A console program that covers the basics of Java.

- JDK, JRE and JVM, and how Java code is compiled and run
- Variables, operators, input and output
- Conditions and loops (even or odd check, multiplication table)
- Arrays (highest mark and average)
- Strings (reverse a word and check for a palindrome)

## Module 2: Student Management System
**File:** `StudentManagementSystem.java`

A menu-driven console app to add, view, search, edit and delete student records. Records are saved in a text file.

- Methods and method overloading
- `HashMap`, `ArrayList` and `HashSet`
- Exception handling with `try-catch`, `throw` and `throws`
- File reading and writing

## Module 3: Banking Management System
**Files:** `BankingSystem.java`, `Design.md`

A console app with Savings and Current accounts. It supports deposit, withdrawal, balance check and transaction history.

- Encapsulation: private fields with getters
- Abstraction: abstract class `Account` and interface `Transactable`
- Inheritance: `SavingsAccount` and `CurrentAccount` extend `Account`
- Polymorphism: each account type sets its own minimum balance
- Input checks for the name, account type and amounts

`Design.md` has the class diagram and the design notes.

## Module 4: Java and MySQL (JDBC)
**Files:** `StudentDB.java`, `schema.sql`

A console app that adds, views, updates and deletes students in a MySQL database. It also records fee payments.

- JDBC connection and `PreparedStatement`
- CRUD operations from Java
- A transaction with `commit` and `rollback` for fee payments

**Setup**
1. Install MySQL Server and MySQL Workbench.
2. Run `schema.sql` in Workbench. It creates the `college` database with the `students` and `payments` tables.
3. Download MySQL Connector/J and add the `.jar` file to the project.
4. Run `StudentDB.java`. Enter your MySQL password when asked, or set the `DB_PASSWORD` environment variable.

## Module 5: User Management REST API
**Folder:** `Module_5/userapi/userapi`

A Spring Boot REST API with create, read, update and delete for users. It uses controller, service and repository layers, JPA with MySQL, input validation and JSON error messages. It was tested with Postman.

Run it from the folder that has `pom.xml`:
```
$env:DB_PASSWORD="your_mysql_password"
.\mvnw.cmd spring-boot:run
```

## Module 6: E-commerce Backend (Capstone)
**Folder:** `ecommerce`

A Spring Boot REST API for customers, products and orders. Stock is checked and updated in one transaction. See the README inside the folder for the architecture, ER diagram and API documentation.

## Tools used
Java, Spring Boot, Maven, MySQL, JDBC, JPA/Hibernate, VS Code, Postman, Git and GitHub.

## Note
Database passwords are not stored in this repository. The projects read the password from the `DB_PASSWORD` environment variable.
