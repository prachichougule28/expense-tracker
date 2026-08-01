# Smart Expense Tracker API

## What I Built
I developed a REST API using Java and Spring Boot to manage personal expenses. The application stores data in memory and provides the following features:

- Add a new expense
- View all expenses
- Filter expenses by category
- Calculate total expenses
- Calculate total expenses by category
- Delete an expense

1.This application stores expense data in memory.
2.No database setup or external configuration is required.
3.All data is reset whenever the application is restarted.

## Technologies Used
- Java 21
- Spring Boot
- Maven
- JUnit 5

## How to Install
1. Clone the repository: git clone https://github.com/prachichougule28/expense-tracker.git

2. Navigate to the project directory: cd expense-tracker

3. Install the project dependencies: mvn clean install

## How to Run the Server
1. Using Maven: mvn spring-boot:run

2. Using IntelliJ IDEA:
Open the project in IntelliJ IDEA and run the `ExpenseTrackerApplication.java` file.

After the application starts successfully, the API will be available at: http://localhost:8080

## How to Run the Tests
Run the following command from the project directory:
mvn test

All JUnit test cases will be executed automatically.

## API Endpoints

1.POST - Add a New Expense
- URL: `http://localhost:8080/expenses`

2.GET - View All Expenses
- URL: `http://localhost:8080/expenses`

3.GET - Filter Expenses by Category
- URL: `http://localhost:8080/expenses/category/Food`
> Replace `Food` with any category name.

4.GET - Calculate Total Expenses
- URL: `http://localhost:8080/expenses/total`

5.GET - Calculate Total Expenses by Category
- URL: `http://localhost:8080/expenses/total/Food`
> Replace `Food` with any category name.

6.DELETE - Delete an Expense
- URL: `http://localhost:8080/expenses/1`
> Replace `1` with the expense ID you want to delete.

## Sample Expense JSON: 
{
  "id": 1,
  "title": "Breakfast",
  "amount": 50,
  "category": "Food",
  "date": "2026-07-31"
}
