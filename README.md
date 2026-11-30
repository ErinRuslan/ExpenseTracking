# Expense Tracking API

## Overview

Expense Tracking API built using Spring Boot and Microsoft SQL Server.
This API provides functionality for getting customers, currencies, and managing expenses.

## Prerequisites

- Java 17
- Maven 3+
- Microsoft SQL Server Express / SQL Server
- IntelliJ IDEA (optional, else may use any other IDE)

## Database Setup

Create a database named TESTDB if not already existing:
```sql
CREATE DATABASE TESTDB
```

Execute the provided SQL scripts in the following order: (provided in the repository, under path src/scripts)

1. Create Tables.sql
2. Add Data.sql

## Application Configuration

Update the datasource configuration in:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:sqlserver://localhost;instanceName=SQLEXPRESS;databaseName=TESTDB;encrypt=false

spring.datasource.username=<username>
spring.datasource.password=<password>

spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=none
```

## Running the Application

Run the main application class:
```text
ExpenseTrackingApplication
```

The application will start on:
```text
http://localhost:8080
```

Then you can test the APIs using Postman

---

# API Endpoints

## Customer

### Search Customer by Name

```http
GET /api/customer/GetByName?name=A
```

### Get All

```http
GET /api/customer/GetAll
```

---

## Currency

### Get All

```http
GET /api/currency/GetAll
```

---

## Expense

### Get Expense by ID

```http
GET /api/expense/GetByID/{id}
```

### Get Expenses by Customer

```http
GET /api/expense/GetByCustomerID/{customerId}?page=0
```

Page size has been hardcoded to 10


### Create Expense

```http
POST /api/expense/
```

Sample Request Body:

```json
{
    "Description": "Fish",
    "Amount": 11.11,
    "CustomerID": 1,
    "CurrencyID": 2,
    "ExpenseDate": "2026-11-20T12:57:06.690"
}
```

### Update Expense

```http
PUT /api/expense/
```

Sample Request Body:

```json
{
    "Description": "Grab Car",
    "ExpenseDate": "2026-11-10T12:27:06.690",
    "ExpenseID": 4
}
```
