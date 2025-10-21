INSERT INTO semester(code, name, start_date, end_date) 
   VALUES ('FA25', 'Fall 2025', '2025-08-25', '2025-12-19'),
          ('SP26', 'Spring 2026', '2026-01-12', '2026-05-08');

INSERT INTO course(code, department, subject, number, title, credit) 
   VALUES ('CSCI-C200', 'CSCI', 'C', '200', 'Intro to Computers & Programming', 4),
          ('CSCI-C211', 'CSCI', 'C', '211', 'Intro to Computer Science', 4),
          ('CSCI-C212', 'CSCI', 'C', '212', 'Intro to Software Systems', 4),
          ('CSCI-C241', 'CSCI', 'C', '241', 'Discrete Structures', 3),
          ('CSCI-C343', 'CSCI', 'C', '343', 'Data Structures', 3),
          ('CSCI-B351', 'CSCI', 'B', '351', 'Intro to Artificial Intelligence', 3),
          ('CSCI-B365', 'CSCI', 'B', '365', 'Intro to Data Analysis and Mining', 3),
          ('CSCI-C291', 'CSCI', 'C', '291', 'System Programming with C and Unix', 3);
         -- add other courses here

WITH prereq(code, prereq_code, concurrent) AS (
   VALUES ('CSCI-C212', 'CSCI-C200', FALSE),
          ('CSCI-C241', 'CSCI-C212', TRUE),
          ('CSCI-C291', 'CSCI-C200', FALSE),
          ('CSCI-C343', 'CSCI-C241', FALSE),
          ('CSCI-B351', 'CSCI-C200', FALSE)
         --  add other prereq dependencies here
         -- if concurrent = TRUE then they are allowed to be taken concurrently
)
INSERT INTO prerequisite(course_id, prereq_course_id, allow_concurrent)
SELECT c1.id, c2.id, prereq.concurrent
FROM prereq
JOIN course c1 ON c1.code = prereq.code
JOIN course c2 ON c2.code = prereq.prereq_code;

WITH sec(code, sem, num, cap, online) AS (
   VALUES ('CSCI-C200', 'SP26', 9197, 140, FALSE),
          ('CSCI-C212', 'SP26', 1623, 105, FALSE),
          ('CSCI-C212', 'SP26', 4464, 100, FALSE),
          ('CSCI-C212', 'SP26', 11469, 100, FALSE)
         --  add other sections of courses here
)
INSERT INTO section(course_id, sem_id, section_number, capacity, is_online)
SELECT c.id, s.id, sec.num, sec.cap, sec.online
FROM sec
JOIN course c ON c.code = sec.code
JOIN semester s ON s.code = sec.sem;

WITH meet(num, days, start_time, end_time, loc, prof) AS (
   VALUES (9197, 'MW', '11:10 AM', '12:25 PM', 'HH1059', 'Mitja Hmeljak'),
          (1623, 'MW', '3:55 PM', '5:10 PM', 'IF1106', 'Joshua Crotts'),
          (4464, 'MW', '11:10 AM', '12:25 PM', 'IF1106', 'Muazzam Siddiqui'),
          (11469, 'MW', '9:35 AM', '10:50 AM', 'IF1106', 'Muazzam Siddiqui')
         --  add other meetings of course sections here
)
INSERT INTO meeting(section_id, days, start_time, end_time, location, professor)
SELECT s.id, meet.days, meet.start_time::time, meet.end_time::time, meet.loc, meet.prof
FROM meet
JOIN section s ON s.section_number = meet.num;

INSERT INTO student(uid, username, email, first_name, last_name, password)
VALUES (0000000000, 'username', 'teststudent@iu.edu', 'Test', 'Student', '$2a$10$e3B2dcHmXtltK9z6HwZ1xO9pqPaYlE10Mqn.5XvlIZY2u2hThjGoa')
ON CONFLICT (uid) DO UPDATE
  SET password = EXCLUDED.password;