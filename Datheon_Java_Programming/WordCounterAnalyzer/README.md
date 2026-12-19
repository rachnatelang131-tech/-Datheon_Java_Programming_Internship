# 📝 Word Counter & Text Corpus Analyzer

<p align="center">
  <strong>A Text Analysis Application Built Using Core Java</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-25-orange?logo=openjdk" alt="Java 25">
  <img src="https://img.shields.io/badge/IDE-IntelliJ%20IDEA-blue?logo=intellijidea" alt="IntelliJ IDEA">
  <img src="https://img.shields.io/badge/Project-Text%20Analyzer-success" alt="Text Analyzer">
  <img src="https://img.shields.io/badge/Status-Completed-brightgreen" alt="Completed">
</p>

---

## 📌 About The Project

The **Word Counter & Text Corpus Analyzer** is a console-based Java application developed using Core Java and Object-Oriented Programming concepts.

The application analyses user-provided text and generates useful statistics, including total word count, character count, sentence count, unique words, and word frequency.

It also supports reading and analysing text files, making it useful for basic text processing and content analysis.

## ✨ Features

| Feature | Description |
|---|---|
| 📝 Text Input | Accept text directly from the user. |
| 🔢 Word Counter | Calculate the total number of words. |
| 🔤 Character Counter | Count total characters, including spaces and line breaks. |
| 📄 Sentence Counter | Calculate the number of sentences. |
| 🎯 Unique Words | Identify distinct words in the text. |
| 📊 Word Frequency | Display how frequently each word appears. |
| 🏆 Most Frequent Word | Identify the most frequently occurring word. |
| 📂 File Analysis | Read and analyse text from external text files. |

## 🛠️ Technologies Used

- Java 25
- Core Java
- IntelliJ IDEA
- Scanner Class
- HashMap / LinkedHashMap
- HashSet
- Java Collections Framework
- Java File Handling API
- Exception Handling

## 📂 Project Structure

```text
WordCounterAnalyzer/
│
├── src/
│   └── wordcounter/
│       ├── Main.java
│       ├── WordAnalyzer.java
│       └── TextFileReader.java
│
├── .gitignore
└── README.md
```

## 📖 Java Classes Explained

**1. Main.java**
- Displays the application menu.
- Accepts text input from users.
- Provides options for text and file analysis.
- Displays the analysis results.

**2. WordAnalyzer.java**
- Counts total words and characters.
- Calculates sentence count.
- Identifies unique words.
- Generates word frequency statistics.
- Finds the most frequently used word.

**3. TextFileReader.java**
- Reads text from external `.txt` files.
- Checks file availability.
- Handles file-reading exceptions.

## 🔄 Application Workflow

```mermaid
flowchart TD
    A([Start Application]) --> B[Display Menu]
    B --> C{Select Option}
    C -->|1| D[Enter Text]
    C -->|2| E[Enter File Path]
    E --> F[Read Text File]
    D --> G[Analyze Text]
    F --> G
    G --> H[Count Words and Characters]
    H --> I[Calculate Sentences and Unique Words]
    I --> J[Generate Word Frequency]
    J --> K[Display Results]
    K --> B
    C -->|3| L([Exit Application])
```

## 💻 Sample Output

```text
======================================
     WORD COUNTER & TEXT ANALYZER
======================================

1. Analyze Text
2. Analyze Text File
3. Exit

Enter Your Choice: 1

Enter Your Text:
Java is a programming language.
Java is easy to learn.

======================================
             TEXT ANALYSIS
======================================

Total Words       : 10
Total Characters  : 61
Total Sentences   : 2
Unique Words      : 7

--------------------------------------
           WORD FREQUENCY
--------------------------------------

java                 : 2
is                   : 2
a                    : 1
programming          : 1
language             : 1
easy                 : 1
to                   : 1
learn                : 1

Most Frequent Word : java (2 times)
======================================
```

*Sample output is illustrative; actual counts depend on the exact input.*

## ▶️ How to Run the Project

**Prerequisites:**
- JDK 17 or above
- IntelliJ IDEA

**Steps:**

1. Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

2. Open the project in IntelliJ IDEA.
3. Configure the Java JDK.
4. Navigate to `src/wordcounter/Main.java`.
5. Run the `main()` method.
6. Choose an operation from the displayed menu.

## 🧠 Concepts Implemented

- Object-Oriented Programming
- Classes and Objects
- Constructors
- Methods
- Strings and String Manipulation
- Loops and Conditional Statements
- HashMap and LinkedHashMap
- HashSet
- Collections Framework
- File Handling
- Exception Handling

## 🎯 Learning Outcomes

This project helped me gain practical experience in Java programming, text processing, data analysis, collection handling, and file operations.

It strengthened my understanding of how Core Java concepts can be used to develop practical text analysis applications.

## 🚀 Future Enhancements

- Export analysis results to a file.
- Support PDF and DOCX documents.
- Generate graphical word frequency charts.
- Add keyword searching.
- Support multiple file formats.

## 👩‍💻 Developer

**Rachna Telang**

GitHub: [@rachnatelang131-tech](https://github.com/rachnatelang131-tech)

---

<p align="center">
  ⭐ If you find this project useful, consider giving it a star!
</p>

<p align="center">
  <strong>Built with ❤️ using Core Java</strong>
</p>