# Tutor Booking System Exercises

This project contains the solution for the Static & Final Keywords Hands-On Practice.

## Project Structure

```
src/
├── com/
│   └── stemlink/
│       └── tutor/
│           ├── Exercise1.java      # Static Variables
│           ├── Exercise2.java      # Static Methods & Utilities
│           ├── Exercise3.java      # Final Variables & Immutability
│           ├── Exercise4.java      # Builder Pattern
│           ├── SessionRequest.java # SessionRequest Class (for Ex4)
│           ├── BookingSystem.java  # Complete Mini-System (Ex5)
│           ├── model/              # Model classes (Student, Mentor, Subject, Booking)
│           ├── util/               # Utility classes (BookingValidator, FeeCalculator, etc.)
│           └── constants/          # PlatformConstants
```

## How to Run

### Prerequisites
- Java 21 SDK

### Running Exercises

Compile the code from the `src` directory or project root.

**Exercise 1:**
```bash
javac -d out src/com/stemlink/tutor/Exercise1.java
java -cp out com.stemlink.tutor.Exercise1
```

**Exercise 2:**
```bash
javac -d out src/com/stemlink/tutor/util/*.java src/com/stemlink/tutor/Exercise2.java
java -cp out com.stemlink.tutor.Exercise2
```

**Exercise 3:**
```bash
javac -d out src/com/stemlink/tutor/model/Booking.java src/com/stemlink/tutor/Exercise3.java
java -cp out com.stemlink.tutor.Exercise3
```

**Exercise 4:**
```bash
javac -d out src/com/stemlink/tutor/util/*.java src/com/stemlink/tutor/SessionRequest.java src/com/stemlink/tutor/Exercise4.java
java -cp out com.stemlink.tutor.Exercise4
```

**Exercise 5 (Booking System):**
```bash
javac -d out src/com/stemlink/tutor/constants/*.java src/com/stemlink/tutor/util/*.java src/com/stemlink/tutor/model/*.java src/com/stemlink/tutor/BookingSystem.java
java -cp out com.stemlink.tutor.BookingSystem
```

## Features Implemented
- **Static Variables**: Student ID generation and total counters.
- **Static Methods**: Utility classes for validation, fees, and formatting.
- **Immutability**: `Booking` and `Subject` classes are immutable.
- **Builder Pattern**: `SessionRequest` creation using fluent builder.
- **System Integration**: Full booking flow with validation and statistics.
