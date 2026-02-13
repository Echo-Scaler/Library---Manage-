# Library Management System - Java Mini Project

## 📚 Project Overview
A console-based Library Management System built in Java that demonstrates core OOP concepts, collections, and basic CRUD operations.

## ✨ Features
- **Book Management**: Add, remove, search, and display books
- **Member Management**: Register members and track their information
- **Borrowing System**: Borrow and return books with availability tracking
- **Search Functionality**: Find books by title
- **Interactive Menu**: User-friendly console interface

## 🏗️ Project Structure
```
LibraryManagementSystem/
├── Book.java                    # Book entity class
├── Member.java                  # Member entity class
├── Library.java                 # Core library operations
└── LibraryManagementSystem.java # Main application with UI
```

## 🎯 Concepts Demonstrated
1. **Object-Oriented Programming**
   - Classes and Objects
   - Encapsulation (private fields, public methods)
   - toString() method overriding

2. **Data Structures**
   - ArrayList for dynamic collections
   - Stream API for searching and filtering

3. **Exception Handling**
   - Input validation
   - NumberFormatException handling

4. **Java Features**
   - Scanner for user input
   - String formatting
   - Lambda expressions
   - Optional class usage

## 🚀 How to Run

### Compile all files:
```bash
javac Book.java Member.java Library.java LibraryManagementSystem.java
```

### Run the application:
```bash
java LibraryManagementSystem
```

## 💡 Sample Usage

### The system comes pre-loaded with sample data:

**Books:**
- Effective Java by Joshua Bloch
- Head First Java by Kathy Sierra
- Clean Code by Robert Martin
- Design Patterns by Gang of Four

**Members:**
- Alice Johnson (M001)
- Bob Smith (M002)

### Example Operations:

1. **Borrow a book:**
   - Select option 6
   - Enter Member ID: M001
   - Enter Book ISBN: 978-0134685991

2. **Search for books:**
   - Select option 3
   - Enter search term: "Java"

3. **View member's borrowed books:**
   - Select option 8
   - Enter Member ID: M001

## 🎨 Menu Interface
```
╔════════════════════════════════════════╗
║   LIBRARY MANAGEMENT SYSTEM            ║
╠════════════════════════════════════════╣
║  1. Add New Book                       ║
║  2. Display All Books                  ║
║  3. Search Books                       ║
║  4. Register New Member                ║
║  5. Display All Members                ║
║  6. Borrow Book                        ║
║  7. Return Book                        ║
║  8. View Member's Borrowed Books       ║
║  9. Exit                               ║
╚════════════════════════════════════════╝
```

## 🔧 Possible Enhancements
- Add due dates and late fees
- Implement file persistence (save/load data)
- Add book categories/genres
- Member borrowing limits
- Reservation system
- Database integration
- GUI interface using Swing/JavaFX

## 📝 Learning Outcomes
- Understanding OOP principles in Java
- Working with collections and data structures
- Implementing business logic
- Creating interactive console applications
- Input validation and error handling
- Code organization and modularity

## 👨‍💻 Author
Created as a mini Java project to demonstrate fundamental programming concepts.

---
**Happy Coding! 🚀**
