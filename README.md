# Student Record Management System

A JavaFX + JDBC + PostgreSQL application for managing student records.

## Prerequisites

- Java 17 or higher
- Maven
- PostgreSQL

## Setup Instructions

### 1. Database Setup

Run the `database.sql` script in PostgreSQL to create the database and table:

```bash
psql -U postgres -f database.sql
```

Or via pgAdmin:
1. Open pgAdmin
2. Connect to your PostgreSQL server
3. Open Query Tool
4. Run the contents of `database.sql`

### 2. Configure Database Password

Open `src/main/java/com/studentapp/DBConnection.java` and change the password:

```java
// Change this to your PostgreSQL password
String password = "your_password";
```

### 3. Run the Application

```bash
mvn clean javafx:run
```

## Usage

- **Add**: Enter student details and click "Add" to insert a new record
- **Update**: Select a row from the table, modify fields, and click "Update"
- **Delete**: Select a row and click "Delete" to remove the student
- **Clear**: Click "Clear" to reset all input fields