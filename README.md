# Library Management System

A console-based Library Management System in Java.

## Project Structure
- `src/Main.java`: The entry point of the application.
- `src/models`: Contains data classes (Book, Member, Transaction).
- `src/services`: Contains business logic (LibraryService).
- `src/utils`: Contains file handling logic.
- `src/exceptions`: Custom exception handling.
- `data/`: Directory where application data is stored (generated after first run).
- `bin/`: compiled java classes.

## Features
- Add Books and Members
- Search for Books and Members
- Issue and Return Books
- View Transactions
- Data Persistence (Files)

## How to Run
1. **Compile**:
   ```bash
   javac -d bin src/exceptions/*.java src/models/*.java src/utils/*.java src/services/*.java src/Main.java
   ```
2. **Run**:
   ```bash
   java -cp bin Main
   ```
