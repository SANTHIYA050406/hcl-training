
USE CourseDB;

-- COMMIT demonstration
START TRANSACTION;

UPDATE Enrollment
SET marks = 95
WHERE enrollment_id = 1;

COMMIT;

SELECT * FROM Enrollment
WHERE enrollment_id = 1;

-- ROLLBACK demonstration
START TRANSACTION;

UPDATE Enrollment
SET marks = 50
WHERE enrollment_id = 1;

ROLLBACK;

SELECT * FROM Enrollment
WHERE enrollment_id = 1;
