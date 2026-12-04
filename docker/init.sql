SET NAMES utf8mb4;

CREATE TABLE employees (
    id  BIGINT  NOT NULL AUTO_INCREMENT PRIMARY KEY,
    first_name  VARCHAR(100)    NOT NULL,
    second_name VARCHAR(100),
    first_surname   VARCHAR(100)    NOT NULL,
    second_surname  VARCHAR(100),
    gender  VARCHAR(20)    NOT NULL,
    birth_date  DATE    NOT NULL,
    role    VARCHAR(100)    NOT NULL,
    active  BOOLEAN    NOT NULL DEFAULT TRUE,
    created_on  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO employees
    (first_name, second_name, first_surname, second_surname, gender, birth_date, role, active)
VALUES
    ('Cristina', 'Rivera', 'Garza', NULL, 'FEMALE', '1990-12-04', 'Backend Developer', TRUE),
    ('Mariano', NULL, 'Azuela', 'Gonzalez', 'MALE', '1985-02-14', 'Frontend Developer', TRUE),
    ('Xavier', NULL, 'Velasco', NULL, 'MALE', '1971-05-10', 'Project Architect', TRUE),
    ('Ramón', 'Modesto', 'Lopez-Velarde', 'Berumen', 'MALE', '1995-07-21', 'Backend Developer', TRUE),
    ('Juan', 'Nepomuceno', 'Pérez', 'Rulfo', 'MALE', '1991-09-19', 'Project Manager', FALSE),
    ('Rosario', 'Alicia', 'Castellanos', 'Figueroa', 'FEMALE', '2001-11-24', 'QA Engineer', TRUE)