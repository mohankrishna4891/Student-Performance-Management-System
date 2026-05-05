# Student Performance Management System

## Project Overview
Student Performance Management System is a collection-based console application developed in Java to manage student academic records efficiently.

This application allows an admin to:

- Add students
- Update student marks
- Delete students
- Search students
- View student details
- Sort students
- Display top performers

The project demonstrates practical implementation of Java Collection Framework and OOP concepts.

---

## Technologies Used

- Java
- Collection Framework
- OOP Concepts
- Exception Handling

---

## Collections Used

### HashMap
```java
Map<Integer, Student> studentMap;
```
Used to store student records with fast lookup using student ID.

---

### HashSet
```java
Set<String> subjects;
```
Prevents duplicate subject entries.

---

### ArrayList
```java
List<Student>
```
Used for sorting students.

---

### PriorityQueue
```java
PriorityQueue<Student>
```
Used for displaying top performers.

---

## Features

### Add Student
- Accepts student ID and name
- Prevents duplicate IDs

### Add Marks
- Adds subject-wise marks
- Prevents invalid marks

### Delete Student
- Removes student safely using Iterator

### Search Student
- Searches student by ID

### Sorting
- Sort by ID
- Sort by Name
- Sort by Average Marks

### Top Performers
- Displays top N students

---

## Project Structure

com.project
│
 model -> Student.java
│
service -> StudentService.java
│ exception -> DuplicateStudentException.java 
            -> InvalidMarksException.java
│ main -> Main.java

---

## How to Run

Compile:

javac Main.java

Run:

java Main

---

## Future Enhancements

- File storage
- Database integration
<<<<<<< HEAD
- GUI/Web version
=======
- GUI/Web version
>>>>>>> c0dec4e83bddba0fe2e11d999fd5744b00d70b52
