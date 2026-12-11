
CREATE DATABASE CourseManagementDB;
USE CourseManagementDB;

CREATE TABLE Student (
                         student_id INT PRIMARY KEY,
                         student_name VARCHAR(100) NOT NULL,
                         department VARCHAR(50) NOT NULL,
                         email VARCHAR(100) UNIQUE,
                         admission_date DATE
);

CREATE TABLE Course (
                        course_id INT PRIMARY KEY,
                        course_name VARCHAR(100) NOT NULL,
                        category VARCHAR(50),
                        course_fee DECIMAL(10,2),
                        CHECK (course_fee >= 0)
);

CREATE TABLE Enrollment (
                            enrollment_id INT PRIMARY KEY,
                            student_id INT,
                            course_id INT,
                            enrollment_date DATE,
                            status VARCHAR(20),
                            FOREIGN KEY (student_id) REFERENCES Student(student_id),
                            FOREIGN KEY (course_id) REFERENCES Course(course_id),
                            CHECK (status IN ('Enrolled', 'Completed', 'Cancelled'))
);

CREATE TABLE Payment (
                         payment_id INT PRIMARY KEY,
                         enrollment_id INT,
                         amount DECIMAL(10,2),
                         payment_date DATE,
                         payment_status VARCHAR(20),
                         FOREIGN KEY (enrollment_id) REFERENCES Enrollment(enrollment_id),
                         CHECK (amount >= 0),
                         CHECK (payment_status IN ('Successful', 'Pending', 'Failed'))
);

INSERT INTO Student VALUES
                        (1, 'Arun', 'EEE', 'arun@gmail.com', '2025-06-10'),
                        (2, 'Priya', 'CSE', 'priya@gmail.com', '2025-06-11'),
                        (3, 'Karthik', 'ECE', 'karthik@gmail.com', '2025-06-12'),
                        (4, 'Divya', 'EEE', 'divya@gmail.com', '2025-06-13'),
                        (5, 'Rahul', 'IT', 'rahul@gmail.com', '2025-06-14'),
                        (6, 'Sneha', 'CSE', 'sneha@gmail.com', '2025-06-15'),
                        (7, 'Vijay', 'MECH', 'vijay@gmail.com', '2025-06-16'),
                        (8, 'Meena', 'EEE', 'meena@gmail.com', '2025-06-17'),
                        (9, 'Ajay', 'IT', 'ajay@gmail.com', '2025-06-18'),
                        (10, 'Nisha', 'ECE', 'nisha@gmail.com', '2025-06-19'),
                        (11, 'Manoj', 'CSE', 'manoj@gmail.com', '2026-02-01');

INSERT INTO Course VALUES
                       (101, 'Java Programming', 'Programming', 8000),
                       (102, 'Python Programming', 'Programming', 12000),
                       (103, 'SQL and DBMS', 'Database', 6000),
                       (104, 'Web Development', 'Development', 18000),
                       (105, 'Data Analytics', 'Analytics', 20000);

INSERT INTO Enrollment VALUES
                           (1, 1, 101, '2026-01-01', 'Completed'),
                           (2, 1, 102, '2026-01-02', 'Enrolled'),
                           (3, 2, 101, '2026-01-03', 'Completed'),
                           (4, 2, 103, '2026-01-04', 'Enrolled'),
                           (5, 3, 102, '2026-01-05', 'Completed'),
                           (6, 3, 104, '2026-01-06', 'Enrolled'),
                           (7, 4, 101, '2026-01-07', 'Enrolled'),
                           (8, 4, 105, '2026-01-08', 'Completed'),
                           (9, 5, 103, '2026-01-09', 'Enrolled'),
                           (10, 5, 104, '2026-01-10', 'Completed'),
                           (11, 6, 101, '2026-01-11', 'Enrolled'),
                           (12, 7, 102, '2026-01-12', 'Completed'),
                           (13, 8, 103, '2026-01-13', 'Enrolled'),
                           (14, 9, 104, '2026-01-14', 'Enrolled'),
                           (15, 10, 105, '2026-01-15', 'Completed');

INSERT INTO Payment VALUES
                        (1, 1, 8000, '2026-01-02', 'Successful'),
                        (2, 2, 12000, '2026-01-03', 'Pending'),
                        (3, 3, 8000, '2026-01-04', 'Successful'),
                        (4, 4, 6000, '2026-01-05', 'Failed'),
                        (5, 5, 12000, '2026-01-06', 'Successful'),
                        (6, 6, 18000, '2026-01-07', 'Pending'),
                        (7, 7, 8000, '2026-01-08', 'Successful'),
                        (8, 8, 20000, '2026-01-09', 'Successful'),
                        (9, 9, 6000, '2026-01-10', 'Pending'),
                        (10, 10, 18000, '2026-01-11', 'Successful'),
                        (11, 11, 8000, '2026-01-12', 'Failed'),
                        (12, 12, 12000, '2026-01-13', 'Successful'),
                        (13, 13, 6000, '2026-01-14', 'Successful'),
                        (14, 14, 18000, '2026-01-15', 'Pending'),
                        (15, 15, 20000, '2026-01-16', 'Successful');

SELECT * FROM Student WHERE department = 'EEE';

SELECT * FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;

SELECT s.student_id, s.student_name,
       COUNT(e.course_id) AS total_courses
FROM Student s
         INNER JOIN Enrollment e ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(e.course_id) > 1;

SELECT s.student_id, s.student_name,
       e.course_id, e.enrollment_date
FROM Student s
         LEFT JOIN Enrollment e ON s.student_id = e.student_id;

SELECT c.course_id, c.course_name,
       COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
         LEFT JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;

SELECT c.course_name,
       COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
         INNER JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;

SELECT SUM(amount) AS total_revenue
FROM Payment
WHERE payment_status = 'Successful';

CREATE VIEW EnrollmentDetails AS
SELECT s.student_name, c.course_name,
       e.enrollment_date, p.payment_status
FROM Student s
         INNER JOIN Enrollment e ON s.student_id = e.student_id
         INNER JOIN Course c ON e.course_id = c.course_id
         INNER JOIN Payment p ON e.enrollment_id = p.enrollment_id;

SELECT * FROM EnrollmentDetails;

CREATE INDEX idx_student_enrollment
    ON Enrollment(student_id);

SHOW INDEX FROM Enrollment;

START TRANSACTION;

UPDATE Payment
SET payment_status = 'Successful'
WHERE payment_id = 2;

COMMIT;

SELECT * FROM Payment WHERE payment_id = 2;

START TRANSACTION;

UPDATE Payment
SET payment_status = 'Failed'
WHERE payment_id = 1;

ROLLBACK;

SELECT * FROM Payment WHERE payment_id = 1;

SELECT s.student_id, s.student_name,
       c.course_name, e.enrollment_id,
       p.payment_status
FROM Student s
         INNER JOIN Enrollment e ON s.student_id = e.student_id
         INNER JOIN Course c ON e.course_id = c.course_id
         LEFT JOIN Payment p ON e.enrollment_id = p.enrollment_id
WHERE p.payment_status IS NULL
   OR p.payment_status IN ('Pending', 'Failed');

SELECT COUNT(*) AS total_students FROM Student;
SELECT COUNT(*) AS total_courses FROM Course;
SELECT COUNT(*) AS total_enrollments FROM Enrollment;
SELECT COUNT(*) AS total_payments FROM Payment;

SHOW TABLES;

DESC Student;
DESC Course;
DESC Enrollment;
DESC Payment;
