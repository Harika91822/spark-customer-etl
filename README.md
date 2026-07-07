# Spark Customer ETL

## Overview

This project demonstrates a customer data cleaning ETL pipeline using Apache Spark and Scala.

## Business Problem

Customer datasets often contain:
- Duplicate records
- Missing values
- Invalid email addresses
- Mixed-case email formatting
- Leading and trailing spaces

This ETL pipeline cleans and standardizes customer data.

## Technologies Used

- Apache Spark
- Scala
- Spark SQL

## ETL Steps

1. Read customer CSV file
2. Remove duplicate records
3. Trim spaces from text columns
4. Convert emails to lowercase
5. Replace null values
6. Validate email addresses
7. Display clean customer data

## Sample Input

```csv
customer_id,name,email,city,phone
1, Hari ,HARI@GMAIL.COM, New York ,1234567890
2,Ravi,ravi@yahoo.com,Chicago,
```

## Output

Clean customer records with:
- Standardized emails
- Null handling
- Email validation status

## Project Structure

```text
spark-customer-etl
│
├── src
│   ├── CustomerETL.scala
│   └── data
│       └── customers.csv
│
├── README.md
├── LICENSE
└── .gitignore
```
## Features

- Read CSV files
- Remove duplicate records
- Trim whitespace from text fields
- Normalize email addresses
- Handle missing values
- Validate email format
- Generate clean customer dataset

## Skills Demonstrated

- Apache Spark
- Scala
- Spark SQL
- Data Cleaning
- ETL Development
- Data Validation
- DataFrame Transformations
## Author

Harika
