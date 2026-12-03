
# Assignment 2 – Modern Java (Java 8–21)

## Project Title
Student Marks Management System Using Stream API and Modern Java Features.

## Aim
To calculate student statistics using Stream API, safely search for students using Optional, assign grades using Switch Expressions and generate a report using Text Blocks.

## Technologies Used
- Java 8–21
- Collections Framework
- Stream API
- Optional
- Switch Expressions
- Text Blocks

## Concepts Used

### 1. Stream API
Used to process student records.

- filter() – Filters passed students.
- count() – Counts passed students.
- mapToInt() – Extracts student marks.
- max() – Finds the highest mark.
- average() – Calculates average marks.

### 2. Optional
Used to safely search for a student using student ID. It handles both student-found and student-not-found situations.

### 3. Switch Expression
Used to assign grades based on student marks.

- 90–100: A
- 80–89: B
- 70–79: C
- 60–69: D
- 50–59: E
- Below 50: F

### 4. Text Blocks
Used to generate a formatted student report using multiline strings.

## Sample Output

Total Students: 10
Passed Students: 7
Highest Mark: 92
Average Mark: 63.40

## Conclusion
The Student Marks Management System was successfully implemented using modern Java features. Stream API was used to calculate statistics, Optional was used for safe searching, Switch Expressions were used for grading, and Text Blocks were used to generate the report.

## output:
STUDENT SEARCH
Student Found: 105 - Priya - 76

STUDENT GRADES
Arun - 85 - Grade B
Bala - 45 - Grade F
Divya - 92 - Grade A
Kavin - 35 - Grade F
Priya - 76 - Grade C
Ravi - 50 - Grade E
Sneha - 68 - Grade D
Manoj - 40 - Grade F
Karthik - 88 - Grade B
Meena - 55 - Grade E

==================================
STUDENT MARKS REPORT
==================================
Total Students       : 10
Passed Students      : 7
Highest Mark         : 92
Average Mark         : 63.40
==================================