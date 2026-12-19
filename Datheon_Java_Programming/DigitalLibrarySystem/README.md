# 📚 Digital Library Inventory & Checkout Management System

## 📌 Project Overview

The **Digital Library Inventory & Checkout Management System** is a Java-based console application designed to simplify basic library operations.

The system allows users to manage book records, issue books to library members, process book returns, track due dates, and automatically calculate overdue fines.

This project is developed using **Core Java and Object-Oriented Programming (OOP) concepts**.

## 🎯 Objectives

- Manage library book inventory.
- Store book details such as Title, Author, and ISBN.
- Maintain library member information.
- Issue books to registered members.
- Process book returns.
- Track book issue dates and due dates.
- Calculate overdue fines automatically.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **IDE:** IntelliJ IDEA
- **Java Concepts:** OOP, Classes, Objects, Encapsulation, Constructors, Methods
- **Collections:** ArrayList
- **Date Handling:** java.time.LocalDate
- **Date Calculation:** ChronoUnit

## 📂 Project Structure

```text
DigitalLibrarySystem/
│
└── src/
    │
    └── library/
        │
        ├── model/
        │   ├── Book.java
        │   ├── Member.java
        │   └── IssueRecord.java
        │
        ├── service/
        │   └── LibraryService.java
        │
        └── app/
            └── Main.java
```

## ⚙️ Features

### 1. Book Management
- Add new books to the library.
- Store book title, author, and ISBN.
- Check book availability.
- Display all available book records.

### 2. Member Management
- Store member ID.
- Store member name.
- Associate issued books with members.

### 3. Book Checkout
- Issue books to library members.
- Check whether a book is available.
- Prevent issuing an already-issued book.
- Generate an issue record.

### 4. Book Return
- Process book returns.
- Update book availability status.
- Maintain return information.

### 5. Due-Date Tracking
- Automatically generate a due date using `LocalDate`.
- Borrowing period: 14 days.

### 6. Automatic Fine Calculation
- Calculate overdue days using `ChronoUnit.DAYS`.
- Fine: ₹10 per overdue day.
- Display the calculated fine during book return.

## 🧠 Core Java Concepts Implemented

| Concept | Implementation |
|---|---|
| Classes & Objects | Book, Member, IssueRecord |
| Encapsulation | Private data members and getters/setters |
| Constructors | Initialize book and member objects |
| ArrayList | Store books and issue records |
| Methods | Add, display, issue and return books |
| LocalDate | Manage issue and due dates |
| ChronoUnit | Calculate overdue days |
| Packages | Organize classes into separate packages |

## ▶️ How to Run the Project

1. Clone or download this repository.
2. Open IntelliJ IDEA.
3. Select **Open Project**.
4. Open the `DigitalLibrarySystem` folder.
5. Navigate to `src/library/app/Main.java`.
6. Right-click `Main.java`.
7. Select **Run 'Main.main()'**.

## 💻 Sample Output

```text
Book added successfully!
Book added successfully!

LIBRARY BOOKS

Title: Java Programming
Author: James Gosling
ISBN: 101
Status: Available

Title: Python Basics
Author: Guido
ISBN: 102
Status: Available

ISSUING BOOK

Book issued successfully!
Due Date: [Generated Date]

UPDATED BOOK STATUS

Status: Issued

RETURNING BOOK

Book returned successfully!
Overdue Fine: Rs. 0.0

FINAL BOOK STATUS

Status: Available
```

*Note: The due date and fine depend on the actual execution and return dates.*

## 🔮 Future Enhancements

- Add a menu-driven interface.
- Add multiple-member registration.
- Implement book search by title and author.
- Store library records permanently using MySQL.
- Add login functionality for administrators.
- Generate detailed issue and return reports.

## 👩‍💻 Project Information

**Project Name:** Digital Library Inventory & Checkout Management System

**Domain:** Java Development

**Level:** Intermediate

**Technology:** Core Java

**IDE:** IntelliJ IDEA

---

⭐ If you find this project useful, feel free to explore the code and learn from it.

**Developed as a Core Java project to strengthen practical programming and Object-Oriented Programming skills.**