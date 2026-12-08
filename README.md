# Employee Management System

A web-based Employee Management System developed using Java and Spring Boot. It helps administrators manage employee records, departments, attendance, and attendance reports through a user-friendly interface.

## Features

- **Admin Authentication:** Secure admin login and registration.
- **Employee Management:** Add, view, update, and delete employee records.
- **Department Management:** Create and manage departments.
- **Attendance Management:** Mark and manage employee attendance.
- **Bulk Attendance:** Manage attendance for multiple employees.
- **Attendance Reports:** View attendance records and reports.
- **Search and Filter:** Search employees and filter records.
- **Dashboard:** Admin dashboard for managing the system.
- **Dark and Light Mode:** Switch between themes.
- **Responsive Design:** Interface adapts to different screen sizes.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming |
| Spring Boot | Application framework |
| Spring Data JPA | Database operations |
| Spring Security | Authentication and security |
| Hibernate | ORM |
| MySQL | Database |
| Thymeleaf | Server-side HTML rendering |
| HTML5 & CSS3 | Frontend structure and styling |
| Bootstrap 5.3.3 | Responsive UI |
| Maven | Project and dependency management |
| Git & GitHub | Version control |

## Project Requirements

Before running this project, make sure you have:

- Java 17 or later
- MySQL
- STS or Eclipse IDE
- Git

## Database Configuration

1. Create a MySQL database:

   ```sql
   CREATE DATABASE employee_db;
   ```

2. Configure the following environment variables:

   - `DB_USERNAME` – Your MySQL username
   - `DB_PASSWORD` – Your MySQL password

3. Make sure the database is running before starting the application.

**Note:** Database credentials are managed through environment variables and are not stored directly in the source code.

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/rahulgangwar200/EmployeeManagementSystem.git
   ```

2. Open the project in STS or Eclipse as an existing Maven project.

3. Configure the database environment variables.

4. Run the main Spring Boot application:

   `EmployeeManagementSystemApplication.java`

5. Open your browser and visit:

   `http://localhost:8080`

## Project Structure

```text
EmployeeManagementSystem
│
├── src/main/java
│   └── com.example.demo
│       ├── controller
│       ├── entity
│       ├── repository
│       ├── service
│       └── config
│
├── src/main/resources
│   ├── static
│   │   ├── css
│   │   └── js
│   ├── templates
│   └── application.properties
│
├── pom.xml
└── README.md
```

## Developer

**Rahul Gangwar**

B.Tech – Computer Science and Engineering

## Repository

[Employee Management System - GitHub](https://github.com/rahulgangwar200/EmployeeManagementSystem)
