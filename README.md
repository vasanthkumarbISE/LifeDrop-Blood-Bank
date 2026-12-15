# 🩸 LifeDrop – Blood Bank Management System

[![CI](https://github.com/vasanthkumarbISE/LifeDrop-Blood-Bank/actions/workflows/ci.yml/badge.svg)](https://github.com/vasanthkumarbISE/LifeDrop-Blood-Bank/actions/workflows/ci.yml)

**Live Demo:** [Open LifeDrop](https://lifedrop-blood-bank-production.up.railway.app/)

The full Spring Boot application and its database-backed features are hosted on Railway.

A web-based Blood Bank Management System developed using Java, Spring Boot, and MySQL. The application helps manage donors, blood stock, blood groups, and blood bank information.

## 📌 Project Overview

LifeDrop is designed to simplify blood bank operations by organizing donor details and blood stock information in a centralized system.

## ✨ Features

- 📊 Dashboard for blood bank management
- 🩸 Blood stock management
- 🧪 Blood group information
- 👥 Donor management
- 📝 Donor registration
- 🔍 View registered donors
- 🌐 Web-based user interface
- 🗄️ MySQL database integration

## 🛠️ Technologies Used

- **Backend:** Java, Spring Boot, Spring MVC
- **Database:** MySQL
- **Database Operations:** Spring Data JPA
- **Frontend:** HTML, CSS, Thymeleaf (if configured)
- **Build Tool:** Maven

## 💻 Prerequisites

Install the following software:

1. Java JDK
2. MySQL Server
3. Maven or the Maven Wrapper included in the project
4. Git (optional)
5. Web browser

Verify the installations:

```bash
java -version
mvn -version
```

## 📥 Installation and Setup

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

Alternatively, download the ZIP file from GitHub and extract it.

### Step 2: Open the Project

Open Command Prompt or PowerShell and navigate to the project directory containing `pom.xml`.

```powershell
cd "LifeDrop-Blood-Bank"
```

Check the project files:

```powershell
dir
```

### Step 3: Configure the MySQL Database

Open MySQL Workbench or the MySQL command-line client.

Create the database if it does not already exist:

```sql
CREATE DATABASE blood_bank;
```

The default database name is `blood_bank`.

### Step 4: Configure Database Connection

Set these environment variables in the terminal before starting the application. Do not put real passwords in `application.properties` or commit them to GitHub.

```powershell
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "your-mysql-password"
$env:ADMIN_USERNAME = "your-admin-username"
$env:ADMIN_PASSWORD = "choose-a-strong-password"
```

For local development, the app defaults to MySQL at `localhost:3306`; use `MYSQLHOST`, `MYSQLPORT`, and `MYSQLDATABASE` to override the connection details.

## ▶️ How to Run the Project

### Step 1: Open the Terminal

Navigate to the directory containing `pom.xml`.

### Step 2: Start the Application

Using Maven:

```bash
mvn spring-boot:run
```

Or, if the project includes the Maven Wrapper:

```powershell
.\mvnw.cmd spring-boot:run
```

Wait until Spring Boot starts successfully. Keep the terminal running.

### Step 3: Open the Application

#### Live application

- [Home](https://lifedrop-blood-bank-production.up.railway.app/)
- [Register Donor](https://lifedrop-blood-bank-production.up.railway.app/register)
- [Admin Login](https://lifedrop-blood-bank-production.up.railway.app/login)

After signing in, use the admin-only pages:

- [Donors](https://lifedrop-blood-bank-production.up.railway.app/donors)
- [Blood Groups](https://lifedrop-blood-bank-production.up.railway.app/blood-groups)
- [Blood Stock](https://lifedrop-blood-bank-production.up.railway.app/blood-stock)
- [Dashboard](https://lifedrop-blood-bank-production.up.railway.app/dashboard)
- [About](https://lifedrop-blood-bank-production.up.railway.app/about)
- [Contact](https://lifedrop-blood-bank-production.up.railway.app/contact)

The admin-only pages redirect to Admin Login if you are not signed in. To open a local instance instead, visit `http://localhost:8080/` after starting the application.

### Step 4: Stop the Application

Press `Ctrl + C` in the terminal.

## 📁 Project Structure

```text
blood-bank/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── src/
│   └── main/
│       ├── java/
│       │   └── blood_bank/
│       │       ├── controller/
│       │       ├── entity/
│       │       ├── repository/
│       │       └── ...
│       └── resources/
│           ├── application.properties
│           └── templates/
└── README.md
```

The exact structure may vary depending on your implementation.

## 🗄️ Database Tables

The project database may contain tables such as:

- `donors` – stores donor information
- `blood_stock` – stores blood stock details
- `blood_requests` – stores blood requests

The actual tables and columns depend on your database schema and entity classes.

## 🐛 Troubleshooting

**MySQL connection error**
- Ensure MySQL Server is running.
- Verify the database name, username, password, and port.

**Maven command not recognized**
- Install Maven or use `mvnw.cmd` if available.

**Port 8080 already in use**
- Stop the other application using the port or configure a different port.

**Page not found**
- Verify the URL and controller mapping.
- Check the Spring Boot terminal for errors.

**Database tables are missing**
- Check the entity mappings and database configuration.
- Back up existing data before changing database settings.

## Deploy on Railway

1. In Railway, create a project from the existing GitHub repository and select the `main` branch. Railway detects the root `Dockerfile` and builds the app.
2. Add a MySQL database service to the Railway project.
3. In the application service variables, reference the database service's `MYSQLHOST`, `MYSQLPORT`, `MYSQLDATABASE`, `MYSQLUSER`, and `MYSQLPASSWORD` variables. For a database service named `MySQL`, use references such as `${{MySQL.MYSQLHOST}}`.
4. Set `ADMIN_USERNAME` and `ADMIN_PASSWORD` in the application service variables. Use a unique username and strong password; never commit them.
5. Generate a public domain for the application service. New commits pushed to `main` will redeploy the app.

The app listens on Railway's `PORT`. Hibernate creates or updates the tables at startup. Check Railway's pricing and usage limits for always-on hosting.

## 🚀 Future Enhancements

- Blood availability search
- Blood request management
- Low-stock notifications
- Donor eligibility tracking
- Dashboard statistics
- Improved security and access control
- Cloud deployment

## 🎯 Project Objective

The objective of LifeDrop is to simplify blood bank information management through a web application while demonstrating practical skills in Java, Spring Boot, MySQL, and backend development.
