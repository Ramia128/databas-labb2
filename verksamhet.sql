CREATE TABLE department
(
    department_id INT AUTO_INCREMENT PRIMARY KEY,
    name          VARCHAR(100) NOT NULL,
    location      VARCHAR(100) NOT NULL
);

CREATE TABLE person
(
    person_id     INT AUTO_INCREMENT PRIMARY KEY,
    first_name    VARCHAR(20)  NOT NULL,
    last_name     VARCHAR(20)  NOT NULL,
    email         VARCHAR(100) NOT NULL UNIQUE,
    hire_date     DATE         NOT NULL,
    department_id INT          NOT NULL,
    FOREIGN KEY (department_id) REFERENCES department (department_id)
);

CREATE TABLE access_card
(
    card_number VARCHAR(30) PRIMARY KEY,
    issue_date  DATE NOT NULL,
    expiry_date DATE NOT NULL,
    person_id   INT  NOT NULL UNIQUE,
    FOREIGN KEY (person_id) REFERENCES person (person_id)
);

CREATE TABLE skill
(
    skill_id    INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(40) NOT NULL UNIQUE,
    description VARCHAR(40) NOT NULL
);

CREATE TABLE person_skill
(
    person_id INT NOT NULL,
    skill_id  INT NOT NULL,
    PRIMARY KEY (person_id, skill_id),
    FOREIGN KEY (person_id) REFERENCES person (person_id),
    FOREIGN KEY (skill_id) REFERENCES skill (skill_id)
);

INSERT INTO department (name, location)
VALUES ('IT', 'Stockholm'),
       ('IT', 'Göteborg'),
       ('Logistik', 'Stockholm'),
       ('Logistik', 'Göteborg');

INSERT INTO person (first_name, last_name, email, hire_date, department_id)
VALUES ('Chik', 'Ano', 'chikano@gmail.com', '2021-04-13', 1),
       ('Cecilia', 'Lindström', 'celindstrom@live.se', '2018-09-27', 1),
       ('Karl', 'Svensson', 'ksvensson@gmail.com', '2016-03-01', 3),
       ('Emilia', 'Blohm', 'emiliablohm@hotmail.com', '2025-11-13', 3);

INSERT INTO access_card (card_number, issue_date, expiry_date, person_id)
VALUES ('453200112', '2024-02-01', '2027-02-01', 1),
       ('498772984', '2023-04-01', '2026-04-01', 2),
       ('412004872', '2024-02-01', '2027-02-01', 3);

INSERT INTO skill (name, description)
VALUES ('Java', 'Programmering i Java'),
       ('Git', 'Versionshantering av kod'),
       ('Lagerplanering', 'Planering av lager och leveranser'),
       ('Projektledning', 'Planering av projekt');

INSERT INTO person_skill (person_id, skill_id)
VALUES (1, 1),
       (2, 1),
       (2, 2),
       (3, 3);

-- G1
SELECT p.first_name, p.last_name, d.name AS department
FROM department AS d
         INNER JOIN person AS p
                    ON d.department_id = p.department_id
ORDER BY p.person_id;

-- G2
SELECT d.name, d.location, p.first_name, p.last_name
FROM department AS d
         LEFT JOIN person AS p
                   ON p.department_id = d.department_id
ORDER BY d.department_id;

-- VG1
SELECT p.first_name, p.last_name, d.name AS department, ac.card_number
FROM person AS p
         INNER JOIN department AS d
                    ON p.department_id = d.department_id
         LEFT JOIN access_card AS ac
                   ON p.person_id = ac.person_id
ORDER BY p.person_id;

-- VG2
SELECT d.name AS department,
       d.location,
       p.first_name,
       p.last_name,
       ac.card_number
FROM department AS d
         LEFT JOIN person AS p
                   ON d.department_id = p.department_id
         LEFT JOIN access_card AS ac
                   ON p.person_id = ac.person_id
ORDER BY d.department_id, p.person_id;

-- VG3
SELECT p.person_id,
       p.first_name,
       p.last_name,
       p.email,
       p.hire_date,
       d.department_id,
       d.name        AS department,
       d.location,
       ac.card_number,
       ac.issue_date,
       ac.expiry_date,
       s.name        AS skill_name,
       s.description AS skill_description
FROM person AS p
         LEFT JOIN department AS d ON p.department_id = d.department_id
         LEFT JOIN access_card AS ac ON p.person_id = ac.person_id
         LEFT JOIN person_skill AS ps ON p.person_id = ps.person_id
         LEFT JOIN skill AS s ON ps.skill_id = s.skill_id
WHERE p.person_id = 2
ORDER BY s.skill_id;

SELECT p.person_id,
       p.first_name,
       p.last_name,
       p.email,
       p.hire_date,
       d.department_id,
       d.name        AS department,
       d.location,
       ac.card_number,
       ac.issue_date,
       ac.expiry_date,
       s.name        AS skill_name,
       s.description AS skill_description
FROM person AS p
         LEFT JOIN department AS d ON p.department_id = d.department_id
         LEFT JOIN access_card AS ac ON p.person_id = ac.person_id
         LEFT JOIN person_skill AS ps ON p.person_id = ps.person_id
         LEFT JOIN skill AS s ON ps.skill_id = s.skill_id
WHERE p.person_id = 4
ORDER BY s.skill_id;

-- VG4
-- INNER JOIN
SELECT d.name AS department, d.location, p.first_name, p.last_name
FROM department AS d
         INNER JOIN person AS p ON d.department_id = p.department_id
ORDER BY d.department_id, p.person_id;

-- LEFT JOIN
SELECT d.name AS department, d.location, p.first_name, p.last_name
FROM department AS d
         LEFT JOIN person AS p ON d.department_id = p.department_id
ORDER BY d.department_id, p.person_id;