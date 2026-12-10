
USE CourseDB;

-- Display student names with course names
SELECT
    Student.student_name,
    Course.course_name,
    Enrollment.marks
FROM Enrollment
         INNER JOIN Student
                    ON Enrollment.student_id = Student.student_id
         INNER JOIN Course
                    ON Enrollment.course_id = Course.course_id;
