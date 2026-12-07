Student Management System

A console-based Java application designed to manage student records, course enrollments, and academic results using Object-Oriented Programming (OOP) principles and custom exception handling.

📋 Overview

The Student Management System provides a modular backend architecture (under the com.sms package) to handle core academic administration tasks. Built as an Eclipse Java project, it separates domain models, business logic, and custom error handling to ensure clean, maintainable code.

✨ Features

Student Management: Create, store, and manage student profiles (Student.java).

Course Management: Define and handle available academic courses (Course.java).

Result Tracking: Record, calculate, and associate grades/results with students and courses (Result.java).

Service Layer Architecture: Centralized business logic for managing operations smoothly (StudentService.java).

Custom Exception Handling: Dedicated exceptions (InvalidStudentException.java, InvalidCourseException.java) to gracefully handle invalid IDs, missing records, or erroneous inputs.

📂 Project Structure

## 📁 Project Structure

```text
StudentManagementSystems/
├── src/
│   └── com/
│       └── sms/
│           ├── Course.java                  # Course entity/model class
│           ├── InvalidCourseException.java  # Custom exception for invalid course operations
│           ├── InvalidStudentException.java # Custom exception for invalid student operations
│           ├── Result.java                  # Student result/grade model class
│           ├── Student.java                 # Student entity/model class
│           ├── StudentService.java          # Core business logic and management operations
│           └── Test.java                    # Main entry point / test runner
├── bin/                                     # Compiled Java bytecode (.class files)
├── .settings/                               # Eclipse IDE configuration files
├── .classpath                               # Eclipse project classpath configuration
└── .project                                 # Eclipse project metadata

🛠️ Prerequisites

Java Development Kit (JDK): Version 8 or higher.

IDE (Optional): Eclipse IDE (pre-configured), IntelliJ IDEA, or VS Code.

🚀 Getting Started

Option 1: Running via Command Line (Terminal)

Extract the archive and navigate into the root project directory:

unzip StudentManagementSystems.zip
cd StudentManagementSystems


Compile the source files:

javac -d bin src/com/sms/*.java


Run the application:

java -cp bin com.sms.Test


Option 2: Importing into Eclipse IDE

Open Eclipse IDE.

Go to File > Import... > General > Existing Projects into Workspace.

Click Browse... and select the extracted StudentManagementSystems folder.

Click Finish.

Locate src/com/sms/Test.java in the Package Explorer, right-click it, and select Run As > Java Application.

🧩 Architecture Details

Class / Exception

Role

Student

Encapsulates student attributes (e.g., ID, name, details).

Course

Encapsulates course attributes (e.g., course ID, title, credits).

Result

Links students and courses with their respective performance/marks.

StudentService

Acts as the controller/service layer managing collections of students, courses, and results.

InvalidStudentException

Thrown when operations are attempted on a non-existent or invalid student record.

InvalidCourseException

Thrown when operations are attempted on a non-existent or invalid course record.

Test

Driver class containing the main method to demonstrate and verify system functionality.

📄 License

This project is open-source and available for educational and personal use.# Student-Management-System
