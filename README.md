# Student Placement Management System

A web-based Student Placement Management System developed using Java, JSP, Servlets, JDBC, and MySQL. The application helps students explore job opportunities, check eligibility, apply for jobs, and track their application status. Administrators can manage companies, job listings, applications, and placement statistics.

## Technologies Used

- Java 17
- Core Java and Object-Oriented Programming
- HTML, CSS, JavaScript
- Java Servlets and JSP
- JDBC
- MySQL 8.0
- Apache Maven
- Apache Tomcat 10.1

## Features

### Student Module
- Student Registration and Login
- Student Profile Management
- View Available Jobs
- CGPA-Based Eligibility Checking
- Apply for Eligible Jobs
- Prevent Duplicate Applications
- Search Jobs by Title, Company, and Location
- Sort Jobs by Package and Minimum CGPA
- Track Application Status

### Admin Module
- Admin Login
- Manage Companies (Add, Update, Delete, View)
- Manage Jobs (Add, Update, Delete, View)
- View Student Applications
- Update Application Status
- View Placement Statistics

## DSA Concepts Used

- ArrayList – Storing and managing collections of jobs and applications.
- HashMap – Representing database records.
- Searching – Searching jobs by title, company, and location.
- Sorting – Sorting jobs based on package and minimum CGPA.
- Comparator – Implementing custom sorting logic.
- Collections Framework – Managing and processing data.

## Database

Database Name: `placement_management`

Main Tables:
- students
- admins
- companies
- jobs
- applications

SQL Concepts:
- CRUD Operations
- Primary Key and Foreign Key
- Joins
- Aggregate Functions
- COUNT()
- GROUP BY

The database SQL file is available in the project folder.

## Project Setup

### Prerequisites

Install the following:

1. JDK 17
2. Apache Maven
3. MySQL Server 8.0
4. Apache Tomcat 10.1
5. Visual Studio Code

### Database Configuration

1. Start MySQL Server.
2. Create the database named `placement_management`.
3. Execute the SQL commands from the database SQL file.
4. Configure your MySQL username and password in `DBConnection.java`.

### Build the Project

Open the project directory in the terminal and execute:

```bash
mvn clean package
```

### Deploy on Apache Tomcat

1. Copy the generated WAR file from the `target` folder.
2. Place it inside the Tomcat `webapps` directory.
3. Start the Tomcat server.

### Run the Application

Open the following URL in your browser:

```text
http://localhost:8080/placement-management-system/
```

## Application Modules

- Student Registration and Authentication
- Admin Authentication
- Company Management
- Job Management
- Job Search and Sorting
- Placement Application Management
- Application Tracking
- Placement Statistics

## Project Objective

The main objective of this project is to simplify the campus placement process by providing a centralized platform where students can explore placement opportunities and administrators can efficiently manage companies, job openings, and student applications.

## Author

Harsh Soni