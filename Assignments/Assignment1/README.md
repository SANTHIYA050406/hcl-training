
# Assignment 1 – Functional Interfaces in Java

## Project Title
Student Marks Management System Using Predicate, Function and Consumer.

## Aim
To create a Student class with student ID, name and marks, store at least 10 students in a collection, filter students who scored 50 or above using Predicate, convert student details into a String using Function, and print the results using Consumer.

## Technologies Used
- Java
- Java Collections
- Functional Interfaces
- Stream API
- IntelliJ IDEA

## Program Description

### 1. Student Class
A Student class is created with three variables:
- Student ID
- Student Name
- Student Marks

A constructor is used to initialize student details.

### 2. Collection
- A List is used to store 10 student objects.
- Arrays.asList() is used to initialize the student collection.

### 3. Predicate
- Predicate is used to check a condition.
- It filters students who scored 50 or above.
- It returns true or false.

```java
Predicate<Student> passed = s -> s.marks >= 50;
```

### 4. Function
- Function converts one value into another value.
- It converts student details into a display String.

```java
Function<Student, String> display =
    s -> s.id + " - " + s.name + " - " + s.marks;
```

### 5. Consumer
- Consumer accepts a value and performs an operation.
- It is used to print student details.

```java
Consumer<String> print = s -> System.out.println(s);
```

### 6. Stream Operations

| Operation | Purpose |
|---|---|
| stream() | Creates a stream from the collection |
| filter() | Filters passed students |
| map() | Converts student objects into strings |
| forEach() | Prints the results |

## Sample Output

```text
PASSED STUDENTS
------------------------
101 - Arun - 85
103 - Divya - 92
105 - Priya - 76
106 - Ravi - 50
107 - Sneha - 68
109 - Karthik - 88
110 - Meena - 55
```

## Expected Result

The program successfully filters students who scored 50 or above and displays their ID, name and marks using Java functional interfaces.

## Conclusion

This assignment demonstrates the use of Predicate, Function and Consumer functional interfaces along with Java Collections and Stream API to process student records efficiently.
## output:
PASSED STUDENTS
------------------------
101 - Arun - 85
103 - Divya - 92
105 - Priya - 76
106 - Ravi - 50
107 - Sneha - 68
109 - Karthik - 88
110 - Meena - 55