# Library Management System (Java)

A console-based library system built to practice object-oriented programming in Java.

## Features
- Add books and members
- Search a book by title
- Issue and return books, with checks for books that are missing or already issued
- Show all books with their status (Available or Issued)
- Menu-driven console interface

## Project structure
- `Book.java`: book details and availability
- `Member.java`: member details
- `Library.java`: the main logic (add, search, issue, return, display)
- `Main.java`: the console menu

## How to run
1. Install JDK 21 or newer.
2. Clone or download this repository.
3. Open the `src` folder in IntelliJ IDEA (or compile with `javac *.java`).
4. Run `Main` and choose options from the menu.

## What I learned
Classes and objects, encapsulation, ArrayList, loops, handling edge cases, reading input with Scanner.

## Next steps
- Save books to a file so data is not lost
- Move storage to a SQL database
- Build a web interface
