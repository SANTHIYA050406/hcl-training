```sql
-- Online Course Enrollment and Analytics Management System

-- 1. CREATE DATABASE
CREATE DATABASE IF NOT EXISTS OnlineCourseDB;
USE OnlineCourseDB;

-- 2. CREATE STUDENT TABLE
CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE,
    department VARCHAR(50),
    age INT
);

-- 3. CREATE COURSE TABLE
CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    instructor VARCHAR(50),
    fee DECIMAL(10,2)
);

-- 4. CREATE ENROLLMENT TABLE
CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT,
    course_id INT,
    marks DECIMAL(5,2),
    enrollment_date DATE,
    FOREIGN KEY (student_id) REFERENCES Student(student_id),
    FOREIGN KEY (course_id) REFERENCES Course(course_id)
);

-- 5. INSERT 10 STUDENT RECORDS
INSERT INTO Student VALUES
(1, 'Arun', 'arun@gmail.com', 'CSE', 20),
(2, 'Priya', 'priya@gmail.com', 'ECE', 21),
(3, 'Karthik', 'karthik@gmail.com', 'EEE', 20),
(4, 'Divya', 'divya@gmail.com', 'IT', 22),
(5, 'Rahul', 'rahul@gmail.com', 'CSE', 21),
(6, 'Sneha', 'sneha@gmail.com', 'IT', 20),
(7, 'Vijay', 'vijay@gmail.com', 'ECE', 22),
(8, 'Meena', 'meena@gmail.com', 'EEE', 21),
(9, 'Ajay', 'ajay@gmail.com', 'CSE', 20),
(10, 'Nisha', 'nisha@gmail.com', 'IT', 21);

-- 6. INSERT 5 COURSE RECORDS
INSERT INTO Course VALUES
(101, 'Java Programming', 'Ramesh', 5000),
(102, 'Python Programming', 'Suresh', 4500),
(103, 'Database Management', 'Kumar', 4000),
(104, 'Web Development', 'Priya', 5500),
(105, 'Data Structures', 'Anand', 6000);

-- 7. INSERT ENROLLMENT RECORDS
INSERT INTO Enrollment VALUES
(1, 1, 101, 85, '2026-01-10'),
(2, 2, 102, 90, '2026-01-11'),
(3, 3, 103, 75, '2026-01-12'),
(4, 4, 104, 88, '2026-01-13'),
(5, 5, 105, 92, '2026-01-14'),
(6, 6, 101, 78, '2026-01-15'),
(7, 7, 102, 82, '2026-01-16'),
(8, 8, 103, 70, '2026-01-17'),
(9, 9, 104, 95, '2026-01-18'),
(10, 10, 105, 86, '2026-01-19'),
(11, 1, 102, 89, '2026-01-20'),
(12, 2, 103, 80, '2026-01-21');

-- 8. SELECT QUERIES

-- WHERE
SELECT * FROM Student
WHERE department = 'CSE';

-- IN
SELECT * FROM Student
WHERE department IN ('CSE', 'IT');

-- BETWEEN
SELECT * FROM Student
WHERE age BETWEEN 20 AND 21;

-- LIKE
SELECT * FROM Student
WHERE student_name LIKE 'A%';

-- 9. INNER JOIN
SELECT
    Student.student_id,
    Student.student_name,
    Course.course_name,
    Enrollment.marks
FROM Student
INNER JOIN Enrollment
ON Student.student_id = Enrollment.student_id
INNER JOIN Course
ON Enrollment.course_id = Course.course_id;

-- 10. LEFT JOIN
SELECT
    Student.student_id,
    Student.student_name,
    Course.course_name
FROM Student
LEFT JOIN Enrollment
ON Student.student_id = Enrollment.student_id
LEFT JOIN Course
ON Enrollment.course_id = Course.course_id;

-- 11. GROUP BY, COUNT AND AVG
SELECT
    Course.course_name,
    COUNT(Enrollment.student_id) AS total_students,
    AVG(Enrollment.marks) AS average_marks
FROM Course
INNER JOIN Enrollment
ON Course.course_id = Enrollment.course_id
GROUP BY Course.course_id, Course.course_name;

-- 12. HAVING
SELECT
    Course.course_name,
    COUNT(Enrollment.student_id) AS total_students,
    AVG(Enrollment.marks) AS average_marks
FROM Course
INNER JOIN Enrollment
ON Course.course_id = Enrollment.course_id
GROUP BY Course.course_id, Course.course_name
HAVING AVG(Enrollment.marks) > 80;

-- 13. TRANSACTION USING COMMIT
START TRANSACTION;

INSERT INTO Student VALUES
(11, 'Sanjay', 'sanjay@gmail.com', 'CSE', 22);

COMMIT;

-- Verify COMMIT
SELECT * FROM Student
WHERE student_id = 11;

-- 14. TRANSACTION USING ROLLBACK
START TRANSACTION;

INSERT INTO Student VALUES
(12, 'TestUser', 'test@gmail.com', 'IT', 20);

ROLLBACK;

-- Verify ROLLBACK
SELECT * FROM Student
WHERE student_id = 12;

-- 15. DISPLAY ALL TABLES
SELECT * FROM Student;
SELECT * FROM Course;
SELECT * FROM Enrollment;
```