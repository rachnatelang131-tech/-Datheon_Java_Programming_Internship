🎓 Student Grade Management System

<p align="center">
<strong>A Java-based application to manage student records, track academic performance, and calculate GPA efficiently.</strong>
</p>

<p align="center">
<img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk" alt="Java"/>
<img src="https://img.shields.io/badge/Concepts-OOP-blue?style=for-the-badge" alt="OOP"/>
<img src="https://img.shields.io/badge/Data_Structure-Collections-purple?style=for-the-badge" alt="Collections"/>
<img src="https://img.shields.io/badge/Status-Completed-success?style=for-the-badge" alt="Completed"/>
</p>
---

## 📌 About the Project

The **Student Grade Management System** is a console-based Java application designed to simplify student academic record management.

It allows users to add students, record subject-wise marks, calculate individual GPA, analyze class performance through average and median GPA, and generate detailed student report cards.

This project demonstrates practical implementation of Java programming concepts, Object-Oriented Programming (OOP), Collections Framework, and basic data analysis.

## ✨ Key Features

| Feature                    | Description                                           |
| -------------------------- | ----------------------------------------------------- |
| 👨‍🎓 Student Registration | Add new students using unique student IDs.            |
| 🔍 Student Search          | Find student records using their ID.                  |
| 📝 Marks Management        | Record subject-wise marks.                            |
| 📊 GPA Calculation         | Calculate individual GPA on a 10-point scale.         |
| 📈 Class Average           | Calculate average GPA of the class.                   |
| 📉 Class Median            | Calculate median GPA of the class.                    |
| 📋 Student Report Card     | Generate detailed academic reports.                   |
| 👥 Student Directory       | Display all registered students with their GPA.       |
| 🔐 Duplicate ID Prevention | Prevent registration of students with an existing ID. |

## 🛠️ Technology Stack

- **Programming Language:** Java
- **IDE:** IntelliJ IDEA
- **Data Structures:** ArrayList, HashMap
- **Java Libraries:** java.util, Collections Framework
- **Version Control:** Git and GitHub

## 🏗️ Project Architecture

The project follows a simple modular structure with three main Java classes.

```text
Student_Grade_Management/
│
├── src/
│   ├── Main.java
│   ├── Student.java
│   └── GradeManager.java
│
├── .gitignore
├── README.md
└── Student_Grade_Management.iml
```

### 📦 Class Responsibilities

**1. Student.java**

- Stores student ID and name.
- Maintains subject-wise marks.
- Provides getter methods.
- Adds marks using HashMap.

**2. GradeManager.java**

- Manages the student list.
- Adds and searches students.
- Records subject marks.
- Calculates individual GPA.
- Calculates class average and median.
- Generates student report cards.

**3. Main.java**

- Acts as the entry point.
- Creates student objects.
- Adds sample student records.
- Demonstrates all major functionalities.

## 🔄 System Workflow

```mermaid
flowchart TD
    A([Start Application]) --> B[Initialize GradeManager]
    B --> C[Create Student Objects]
    C --> D[Register Students]
    D --> E[Record Subject Marks]
    E --> F[Calculate Individual GPA]
    F --> G[Calculate Class Statistics]
    G --> H[Display Student Records]
    H --> I[Generate Report Cards]
    I --> J([End])
    
    style A fill:#166534,color:#fff
    style J fill:#166534,color:#fff
    style F fill:#1d4ed8,color:#fff
    style G fill:#1d4ed8,color:#fff
```

## 🧩 Class Relationship Diagram

```mermaid
classDiagram
    class Student {
        -int id
        -String name
        -HashMap~String, Double~ grades
        +Student(int id, String name)
        +getId() int
        +getName() String
        +getGrades() HashMap
        +addMarks(String subject, double marks)
    }

    class GradeManager {
        -ArrayList~Student~ students
        +addStudent(Student student)
        +findStudent(int id) Student
        +recordMarks(int id, String subject, double marks)
        +calculateGPA(Student student) double
        +calculateClassAverage() double
        +calculateClassMedian() double
        +displayAllStudents()
        +generateReportCard(int id)
    }

    class Main {
        +main(String[] args)
    }

    GradeManager "1" -- "*" Student : manages
    Main ..> GradeManager : uses
    Main ..> Student : creates
```

## 📐 GPA Calculation Logic

The system calculates GPA using the average of all subject marks.

**Formula:**

```text
Average Marks = Total Subject Marks / Number of Subjects

GPA = Average Marks / 10
```

**Example:**

| Subject   |   Marks |
| --------- | ------: |
| Java      |      85 |
| Python    |      90 |
| DBMS      |      80 |
| **Total** | **255** |

```text
Average = 255 / 3 = 85

GPA = 85 / 10

Final GPA = 8.50 / 10
```

*Note: This is a simplified GPA calculation used for this project, not an official university grading conversion.*

## 📊 Sample Academic Performance

The following sample data is generated by the Main.java demonstration.

| Student | Java | Python | DBMS |  GPA |
| ------- | ---: | -----: | ---: | ---: |
| Rahul   |   85 |     90 |   80 | 8.50 |
| Priya   |   95 |     88 |   92 | 9.17 |
| Amit    |   75 |     80 |   85 | 8.00 |

### 📈 GPA Distribution

```mermaid
xychart-beta
    title "Student GPA Comparison"
    x-axis ["Rahul", "Priya", "Amit"]
    y-axis "GPA" 0 --> 10
    bar [8.50, 9.17, 8.00]
```

### 📊 Class Performance Summary

| Metric            | Result |
| ----------------- | -----: |
| Total Students    |      3 |
| Highest GPA       |   9.17 |
| Class Average GPA |   8.56 |
| Class Median GPA  |   8.50 |

## 💻 Sample Console Output

```text
Student added successfully!
Student added successfully!
Student added successfully!

===== ALL STUDENTS =====

-----------------------------------------------
ID       NAME                 GPA
-----------------------------------------------
101      Rahul                8.50
102      Priya                9.17
103      Amit                 8.00
-----------------------------------------------

========== STUDENT REPORT CARD ==========

Student ID   : 101
Student Name : Rahul

-----------------------------------------
Subject                  Marks
-----------------------------------------
Java                     85.00
Python                   90.00
DBMS                     80.00
-----------------------------------------

GPA: 8.50 / 10.00

=========================================

Class Average GPA: 8.56
Class Median GPA: 8.50
```

*Note: Subject display order may vary because HashMap does not guarantee iteration order.*

## ⚙️ Installation and Execution

Follow these steps to run the project locally.

### Prerequisites

- Java Development Kit (JDK 8 or above)
- IntelliJ IDEA or another Java IDE
- Git (optional)

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Open the Project

Open the cloned project folder in IntelliJ IDEA.

### Step 3: Compile the Java Files

Navigate to the `src` directory and ensure all three Java files are present.

### Step 4: Run the Application

Open `Main.java` and click the green Run button.

Alternatively, compile and execute through the terminal:

```bash
cd src

javac Student.java GradeManager.java Main.java

java Main
```

## 🧠 Core Java Concepts Demonstrated

This project helped implement and understand:

- Classes and Objects
- Constructors
- Encapsulation
- ArrayList
- HashMap
- Methods and Method Calls
- Loops and Conditional Statements
- Searching and Sorting
- Collections Framework
- Mathematical Calculations
- Modular Programming

## 🚀 Future Enhancements

The project can be expanded with additional functionalities:

- [ ] Java Swing or JavaFX graphical user interface.
- [ ] Database integration using MySQL.
- [ ] Student login and authentication.
- [ ] Faculty and administrator dashboards.
- [ ] Export report cards to PDF.
- [ ] Data persistence and retrieval.
- [ ] Subject-wise performance charts.
- [ ] Input validation and grading rules.

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

1. Designing a modular Java application.
2. Implementing OOP principles.
3. Managing student data using Java Collections.
4. Performing calculations on academic records.
5. Applying searching and sorting techniques.
6. Organizing and maintaining a GitHub project.

## 👩‍💻 Author

**Rachna Telang**

Engineering Student , software developer

📌 Interested in Java Development, Software Engineering, and solving real world problems.

## ⭐ Support

If you find this project interesting or useful, consider giving this repository a ⭐ on GitHub!

Your support motivates me to build more projects and continue learning.

---

\<p align="center">
&#x20; \<strong>Built with ☕ Java and a passion for learning.\</strong>
\</p>
\<p align="center">
&#x20; © 2026 Student Grade Management System
\</p>
