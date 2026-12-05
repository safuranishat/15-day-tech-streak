DROP TABLE IF EXISTS Enrollments;
DROP TABLE IF EXISTS Courses;
DROP TABLE IF EXISTS Students;

-- DAY 6: STUDENT COURSE TRACKER

-- 1. Create Students table
CREATE TABLE Students (
    student_id INTEGER PRIMARY KEY,
    name TEXT NOT NULL,
    email TEXT UNIQUE,
    year INTEGER,
    department TEXT
);

-- 2. Create Courses table
CREATE TABLE Courses (
    course_id INTEGER PRIMARY KEY,
    course_name TEXT NOT NULL,
    duration_weeks INTEGER
);

-- 3. Create Enrollments table
CREATE TABLE Enrollments (
    enrollment_id INTEGER PRIMARY KEY,
    student_id INTEGER,
    course_id INTEGER,
    FOREIGN KEY (student_id) REFERENCES Students(student_id),
    FOREIGN KEY (course_id) REFERENCES Courses(course_id)
);

-- 4. Insert five fictional students
INSERT INTO Students VALUES
(1, 'Safa', 'safa@example.com', 1, 'CSE'),
(2, 'Rabia', 'rabia@example.com', 2, 'IT'),
(3, 'Meerab', 'meerab@example.com', 1, 'CSE'),
(4, 'Kauser', 'kauser@example.com', 3, 'ECE'),
(5, 'Sara', 'sara@example.com', 2, 'CSE');

-- 5. Insert three courses
INSERT INTO Courses VALUES
(101, 'SQL Foundations', 2),
(102, 'Web Development', 4),
(103, 'Python Programming', 6);

-- 6. Insert six enrollments
INSERT INTO Enrollments VALUES
(1, 1, 101),
(2, 2, 102),
(3, 3, 101),
(4, 4, 103),
(5, 5, 102),
(6, 1, 103);

-- QUERY 1: Display all students
SELECT * FROM Students;

-- QUERY 2: Select chosen columns
SELECT name, department FROM Students;

-- QUERY 3: Filter year 1 students
SELECT * FROM Students WHERE year = 1;

-- QUERY 4: Sort students alphabetically
SELECT * FROM Students ORDER BY name ASC;

-- QUERY 5: Display first three students
SELECT * FROM Students LIMIT 3;

-- QUERY 6: Count total students
SELECT COUNT(*) AS total_students FROM Students;

-- QUERY 7: Count students in each year
SELECT year, COUNT(*) AS student_count
FROM Students
GROUP BY year;

-- QUERY 8: Join all three tables
SELECT Students.name, Courses.course_name
FROM Enrollments
INNER JOIN Students
ON Enrollments.student_id = Students.student_id
INNER JOIN Courses
ON Enrollments.course_id = Courses.course_id;

-- SAFE UPDATE: Change Sara's year
UPDATE Students
SET year = 3
WHERE student_id = 5;

-- Verify the update
SELECT * FROM Students
WHERE student_id = 5;