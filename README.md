# Employee Leave Management System

A beginner-friendly Java Servlet web application for managing employee leave requests.

## Features
- Add employees
- Submit leave requests with leave type, dates, and reason
- View employees and leave requests
- Admin can approve or reject pending requests
- Dashboard counts for employees, requests, and pending requests
- Search-friendly employee IDs and leave request IDs

## Technology
- Java 17
- Maven
- Jakarta Servlet 6.0
- HTML and CSS
- Apache Tomcat 10.1+

## Database
No database is used. Data is stored temporarily in Java `ArrayList` collections. All data resets when the Tomcat server/application restarts.

## Build
From the folder containing `pom.xml`, run:

```bash
mvn clean package
```

The WAR file will be generated at:

```text
target/EmployeeLeaveManagementSystem.war
```

## Run on Tomcat
1. Use Apache Tomcat 10.1 or later (Jakarta Servlet 6.0 compatible).
2. Copy `target/EmployeeLeaveManagementSystem.war` into Tomcat's `webapps` folder.
3. Start Tomcat.
4. Open `http://YOUR_EC2_PUBLIC_IP:8080/EmployeeLeaveManagementSystem/`

For local testing, use `http://localhost:8080/EmployeeLeaveManagementSystem/`.

## Jenkins
- Source Code Management: connect your GitHub repository.
- Root POM: `pom.xml`
- Goals: `clean package`
- Archive artifact: `target/*.war`

## Important demo limitations
This is an academic demonstration project. It has no real login/authentication, database persistence, role-based security, or production-grade validation. Do not use it for real employee records.
