# LIBRARY MANAGEMENT SYSTEM — APACHE NETBEANS PROJECT
===================================================
TECHNOLOGY: JSP + Java Servlets + JDBC + MySQL + Apache Tomcat 9 + Maven

REQUIREMENTS
- JDK 8 or newer
- Apache NetBeans with Maven support
- Apache Tomcat 9 (uses javax.servlet APIs)
- MySQL 8 / XAMPP MySQL

DATABASE SETUP
1. Start MySQL in XAMPP.
2. Open http://localhost/phpmyadmin
3. Select Import and choose database.sql, then click Go.
   Alternatively, open the SQL tab and execute database.sql.
4. This creates library_db with books, students and issue_records tables.
5. If your MySQL root account has a password, edit PASSWORD in
   src/main/java/com/lachoo/library/DBUtil.java before running.

OPEN IN NETBEANS
1. Extract the ZIP file.
2. In NetBeans choose File > Open Project and select the extracted
   Library_Management_System folder (the folder containing pom.xml).
3. Wait for Maven to download dependencies.
4. Add Apache Tomcat 9 in Tools > Servers if it is not configured.
5. Right-click the project > Properties > Run and choose Tomcat 9.
6. Right-click the project > Clean and Build.
7. Right-click the project > Run.
8. Open http://localhost:8080/LibraryManagementSystem/

DEMO LOGIN
Username: admin
Password: admin123

FEATURES
- Administrator login/logout with HttpSession
- Dashboard counts for books, students, issued and returned records
- Add, edit, search and delete book records
- Register and delete student records
- Issue available books with a 14-day due date
- Return books and automatically restore available stock
- JDBC PreparedStatement and MySQL transactions for issue/return

IMPORTANT ACADEMIC NOTES
- This is a classroom demonstration, not a production-ready application.
- The demo login is hard-coded. Use password hashing and database-backed users
  before any real deployment. Add CSRF protection and output escaping too.
- Do not delete a book or student while it is referenced by issue_records;
  MySQL foreign keys prevent deletion when circulation history exists.
- Run the application and verify each test yourself before submission.
- JSP scriptlets are used to keep the project straightforward for a lab demo;
  a larger application should separate presentation, controllers and DAO logic.
