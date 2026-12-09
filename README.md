# Student Expense Tracker

A desktop-based Student Expense Tracker developed using JavaFX and MySQL.

The application allows students to record, manage, search, analyze, and export their daily expenses.

## Features

- Add new expenses
- View all expenses
- Update existing expenses
- Delete expenses
- Search and filter expenses
- Calculate total expenses
- Calculate current month's expenses
- View category-wise expense summaries
- Export expenses to CSV
- Store expense data in MySQL database

## Technologies Used

- Java
- JavaFX
- MySQL
- JDBC
- VS Code
- MySQL Workbench

## Project Structure

```text
StudentExpenseTracker/
│
├── src/
│   ├── App.java
│   ├── Database.java
│   ├── Expense.java
│   ├── ExpenseDAO.java
│   └── ExpenseController.java
│
├── lib/
│   └── MySQL Connector/J
│
├── bin/
│   └── Compiled Java classes
│
├── .vscode/
│   └── settings.json
│
└── README.md
```

## Database

The project uses MySQL with the following database:

`student_expense_tracker`

The main table is:

`expenses`

The table stores:

- Expense ID
- Amount
- Category
- Date
- Description

## Application Architecture

```text
JavaFX User Interface
        ↓
ExpenseController
        ↓
ExpenseDAO
        ↓
JDBC
        ↓
MySQL Database
```

## How to Run

Make sure Java, JavaFX, MySQL, and MySQL Connector/J are installed.

Compile the project:

```text
javac --module-path "D:\javafx-sdk-26.0.2\lib" --add-modules javafx.controls -cp "lib/*" -d bin src\*.java
```

Run the application:

```text
java --module-path "D:\javafx-sdk-26.0.2\lib" --add-modules javafx.controls -cp "bin;lib/*" App
```

## CSV Export

The application can export all stored expenses into an `expenses.csv` file.

The exported file contains:

```text
Amount,Category,Date,Description
```

## Future Improvements

- Expense charts and graphs
- User login and authentication
- Monthly budget tracking
- Expense reports
- Improved CSV export formatting

## Author

**Sinjani Sil**

B.Tech Computer Science and Engineering