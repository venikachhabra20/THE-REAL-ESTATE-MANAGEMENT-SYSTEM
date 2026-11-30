# 🏡 Online Real Estate Management System – FindMyprop

A Java-based web application developed to simplify property management and provide users with an organized platform to explore real estate listings.

The system combines a web-based frontend, Java backend technologies, and a MySQL relational database to manage real estate information and user interactions.

## 📌 Project Overview

**FindMyprop – Online Real Estate Management System** is designed to bring property-related information and management operations together in one platform.

It provides a user-friendly interface for exploring properties, viewing agent information, and accessing account-related pages. The backend uses Java Servlets and JDBC to communicate with the MySQL database.

## ✨ Features

### User Interface
- Home page with project introduction.
- Property listing and browsing interface.
- Agent directory.
- Contact page.
- User login interface.
- User registration interface.

### Backend
- Java-based server-side request handling using Jakarta Servlets.
- JDBC connectivity with MySQL.
- Login authentication using BCrypt password hashing.
- Database connectivity and property data retrieval components.

### Database Management
- MySQL relational database.
- Structured user and property records.
- Database tables for agents, transactions, property images, and favorites.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Backend development |
| HTML5 | Web page structure |
| CSS3 | Styling and layout |
| JavaScript | Frontend interactions |
| Jakarta Servlets 6.0 | Server-side processing |
| JDBC | Database connectivity |
| MySQL | Database management |
| Apache Maven | Build and dependency management |
| Apache Tomcat 10.1 | Web application server |
| BCrypt (jBCrypt) | Password hashing |
| Git & GitHub | Version control |

## 📂 Project Structure

```text
THE-REAL-ESTATE-MANAGEMENT-SYSTEM/
│
├── frontend/
│   └── Frontend interface files
│
├── real_estate.sql/
│   └── real_estate.sql
│
├── src/
│   └── main/
│       ├── java/
│       │   ├── DBConnection.java
│       │   ├── LoginServlet.java
│       │   └── Other backend classes
│       │
│       └── webapp/
│           ├── index.html
│           ├── login.html
│           ├── register.html
│           ├── style.css
│           └── Other web resources
│
├── pom.xml
├── .gitignore
└── README.md
```

## 🗄️ Database Design

**Database Name:** `real_estate_systemdb`

The database includes the following main tables:

| Table | Description |
|---|---|
| USERS | Stores user account information |
| AGENTS | Stores real estate agent details |
| PROPERTIES | Stores property information |
| TRANSACTIONS | Stores transaction records |
| PROPERTY_IMAGES | Stores property image information |
| FAVORITES | Maintains users' favorite properties |

The database also includes indexes and views to support structured data retrieval.

### Database Setup

1. Install and start MySQL Server.
2. Open MySQL Workbench.
3. Open the SQL script located at:

   `real_estate.sql/real_estate.sql`

4. Execute the SQL script to create the database and its tables.
5. Verify that `real_estate_systemdb` has been created successfully.

## ⚙️ Installation and Setup

### Prerequisites

Install the following software:

- JDK 17 or later
- Apache Maven
- MySQL Server
- MySQL Workbench
- Apache Tomcat 10.1
- Visual Studio Code or another Java IDE

### 1. Clone the Repository

```bash
git clone https://github.com/venikachhabra20/THE-REAL-ESTATE-MANAGEMENT-SYSTEM.git
```

### 2. Open the Project

```bash
cd THE-REAL-ESTATE-MANAGEMENT-SYSTEM
```

### 3. Configure Database Connection

Configure the database connection in `DBConnection.java`.

Use environment variables for database credentials rather than storing passwords directly in source code.

For Windows PowerShell, configure:

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
```

Make sure the database name, username, password, host, and port match your local MySQL configuration.

### 4. Build the Project

Run the following Maven command from the project root:

```bash
mvn clean package
```

After a successful build, Maven generates:

```text
target/real-estate.war
```

### 5. Deploy Using Apache Tomcat

1. Copy `target/real-estate.war` into the Tomcat `webapps` directory.
2. Start the Tomcat server.
3. Open your browser.
4. Visit:

```text
http://localhost:8080/real-estate/
```

## 🔐 Security Considerations

- BCrypt password hashing is used in the login authentication implementation.
- Database credentials should be maintained through environment variables.
- Private credentials and sensitive configuration files should never be committed to a public GitHub repository.

## 🎯 Project Objectives

- Develop a web-based real estate management platform.
- Implement Java backend development using Jakarta Servlets.
- Understand database connectivity using JDBC.
- Manage structured real estate data using MySQL.
- Implement user authentication and password security.
- Apply software development and version control practices.

## 🚀 Future Enhancements

- Complete user registration and account management.
- Role-based dashboards for administrators, property managers, and tenants.
- Advanced property search and filtering.
- Property booking and inquiry management.
- Improved property management operations.
- Enhanced validation and security.

## 👩‍💻 Team Members

- **Venika Chhabra**
- Priyanshi
- Ananya Roy

## 🔗 Repository

[GitHub – Online Real Estate Management System](https://github.com/venikachhabra20/THE-REAL-ESTATE-MANAGEMENT-SYSTEM)

---

*Developed as an academic project to demonstrate Java web development, database management, and practical software engineering concepts.*
