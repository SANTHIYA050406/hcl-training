
USE CourseDB;

-- Calculate average marks per course
SELECT
    Course.course_name,
    AVG(Enrollment.marks) AS average_marks
FROM Course
         INNER JOIN Enrollment
                    ON Course.course_id = Enrollment.course_id
GROUP BY Course.course_id, Course.course_name;
