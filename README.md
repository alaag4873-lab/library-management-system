# Library Management System

A desktop Library Management System built with **Java Swing**, created to practice the core principles of Object-Oriented Programming.

![Screenshot](screenshots/screenshot.png)

## Features

- Add books (name, ID, author) and magazines (name, ID)
- Prevent duplicate IDs
- Borrow an item (due date is set to 14 days from today)
- Return an item and calculate the late fee automatically
- View item details
- Separate lists for books and magazines

## OOP Concepts Used

| Concept | Where |
|---|---|
| **Abstraction** | `LibraryItem` is an abstract class with abstract methods `getDetails()` and `calculateLateFee()` |
| **Inheritance** | `Book` and `Magazine` extend `LibraryItem` |
| **Polymorphism** | Late fees and details are calculated differently for each item type (Book: 5/day, Magazine: 10/day) |
| **Encapsulation** | Private fields with getters and setters |

## Project Structure

```
src/
├── LibraryItem.java     # Abstract base class
├── Book.java            # Book with author, late fee 5/day
├── Magazine.java        # Magazine, late fee 10/day
├── LibrarySystem.java   # Library logic (add, borrow, return)
├── LibraryFrame.java    # Swing GUI
└── Main.java            # Entry point
```

## How to Run

**Requirements:** JDK 11 or later.

```bash
cd src
javac *.java
java Main
```

Or open the project in IntelliJ IDEA and run `Main`.

## Possible Improvements

- Save data to a file or database
- Custom exceptions for borrow/return errors
- Member class to track who borrowed each item
- Search and filter
- Unit tests with JUnit

## Author

Alaa Gamal - [GitHub](https://github.com/alaag4873-lab)
