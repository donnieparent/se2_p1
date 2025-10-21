DROP TABLE IF EXISTS meeting, section, prerequisite, course, semester, student CASCADE;

CREATE TABLE semester (
   id SERIAL PRIMARY KEY,
   code VARCHAR(20) UNIQUE NOT NULL,
   name VARCHAR(100) NOT NULL,
   start_date DATE NOT NULL,
   end_date DATE NOT NULL
);

CREATE TABLE course (
   id SERIAL PRIMARY KEY,
   code VARCHAR(10) UNIQUE NOT NULL,
   department VARCHAR(4),
   subject VARCHAR(1),
   number VARCHAR(3),
   title VARCHAR(255) NOT NULL,
   credit NUMERIC(1,0)
);

CREATE TABLE prerequisite (
   id SERIAL PRIMARY KEY,
   course_id INT REFERENCES course(id),
   prereq_course_id INT REFERENCES course(id),
   allow_concurrent BOOLEAN DEFAULT FALSE
);

CREATE TABLE section (
   id SERIAL PRIMARY KEY,
   course_id INT REFERENCES course(id),
   sem_id INT REFERENCES semester(id),
   section_number INT,
   capacity INT,
   is_online BOOLEAN DEFAULT FALSE
);

CREATE TABLE meeting (
   id SERIAL PRIMARY KEY,
   section_id INT REFERENCES section(id),
   days VARCHAR(10),
   start_time TIME,
   end_time TIME,
   location VARCHAR(100),
   professor VARCHAR(100)
);

CREATE TABLE student (
   uid VARCHAR(10) PRIMARY KEY,
   username VARCHAR(50) UNIQUE NOT NULL,
   email VARCHAR(100) UNIQUE NOT NULL,
   first_name VARCHAR(50),
   last_name VARCHAR(50),
   password VARCHAR(255) NOT NULL
);

CREATE OR REPLACE VIEW view_semester_courses AS
SELECT DISTINCT
  s.id AS semester_id,
  s.code AS semester_code,
  c.id AS course_id,
  c.code AS course_code,
  c.title AS course_title
FROM section sec
JOIN semester s ON s.id = sec.sem_id
JOIN course c   ON c.id = sec.course_id;