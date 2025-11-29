# Library Management System - PostgreSQL Setup

This document provides instructions for setting up the PostgreSQL database for the Library Management System.

## Prerequisites

- PostgreSQL installed on your local machine
- Basic knowledge of PostgreSQL commands
- Access to psql command-line tool or pgAdmin

## Database Setup Instructions

### 1. Create the Database

Open a terminal and run the following commands:

```bash
# Connect to PostgreSQL as the postgres user
psql -U postgres

# Create the database
CREATE DATABASE librarydb;

# Exit psql
\q
```

Alternatively, you can use pgAdmin to create the database:
1. Open pgAdmin
2. Right-click on "Databases" and select "Create" > "Database"
3. Enter "librarydb" as the name and click "Save"

### 2. Run the Schema Script

Run the following command to create the tables and indexes:

```bash
# Connect to the librarydb database and run the schema.sql script
psql -U postgres -d librarydb -f src/main/resources/schema.sql
```

In pgAdmin:
1. Connect to the librarydb database
2. Open the Query Tool
3. Open the schema.sql file
4. Execute the script

### 3. Load Sample Data (Optional)

Run the following command to load sample data:

```bash
# Connect to the librarydb database and run the data.sql script
psql -U postgres -d librarydb -f src/main/resources/data.sql
```

In pgAdmin:
1. Connect to the librarydb database
2. Open the Query Tool
3. Open the data.sql file
4. Execute the script

### 4. Verify the Setup

Run the following commands to verify that the tables were created and data was loaded:

```bash
# Connect to the librarydb database
psql -U postgres -d librarydb

# List all tables
\dt

# Query the books table
SELECT * FROM books;

# Query the borrow_transactions table
SELECT * FROM borrow_transactions;

# Exit psql
\q
```

## Application Configuration

The application is already configured to connect to the PostgreSQL database. The configuration is in the `application.properties` file:

```properties
# PostgreSQL Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/librarydb
spring.datasource.driverClassName=org.postgresql.Driver
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

If your PostgreSQL installation uses different credentials or port, update these values accordingly.

## Troubleshooting

- **Connection refused**: Make sure PostgreSQL is running on your machine
- **Authentication failed**: Check the username and password in the application.properties file
- **Database not found**: Make sure you created the librarydb database
- **Tables not found**: Make sure you ran the schema.sql script successfully