
CREATE DATABASE IF NOT EXISTS CourseDB;
USE CourseDB;

CREATE TABLE Course (
                        course_id INT PRIMARY KEY,
                        course_name VARCHAR(50) NOT NULL
);

CREATE TABLE Student (
                         student_id INT PRIMARY KEY,
                         student_name VARCHAR(50) NOT NULL
);

CREATE TABLE Enrollment (
                            enrollment_id INT PRIMARY KEY,
                            student_id INT,
                            course_id INT,
                            marks INT,
                            FOREIGN KEY (student_id) REFERENCES Student(student_id),
                            FOREIGN KEY (course_id) REFERENCES Course(course_id)
);

INSERT INTO Course VALUES
                       (101, 'Java'),
                       (102, 'SQL'),
                       (103, 'Python');

INSERT INTO Student VALUES
                        (1, 'Santhiya'),
                        (2, 'Tharunya'),
                        (3, 'Rohith');

INSERT INTO Enrollment VALUES
                           (1, 1, 101, 90),
                           (2, 2, 101, 80),
                           (3, 3, 102, 85),
                           (4, 1, 102, 95),
                           (5, 2, 103, 75);

SHOW TABLES;

SELECT * FROM Course;
SELECT * FROM Student;
SELECT * FROM Enrollment;

