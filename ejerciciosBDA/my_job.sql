DROP DATABASE my_job;
CREATE DATABASE IF NOT EXISTS my_job;
USE my_job;

CREATE TABLE department(
    Dept_no INT(2) PRIMARY KEY,
    Name VARCHAR(14) NOT NULL,
    location VARCHAR(14) NOT NULL
);

CREATE TABLE employee(
    emp_no INT PRIMARY KEY,
    Surname VARCHAR(10) NOT NULL,
    position VARCHAR(10) NOT NULL,
    dir INT,
    Start_date DATE NOT NULL,
    salary INT NOT NULL,
    commission INT,
    Dept_no INT NOT NULL,
    FOREIGN KEY (dir) REFERENCES employee (emp_no),
    FOREIGN KEY (Dept_no) REFERENCES department (Dept_no)
);

INSERT INTO department (Dept_no, Name, location)
VALUES
    (10, "CONTABILIDAD", "SEVILLA"),
    (20, "INVESTIGACION", "MADRID"),
    (30, "VENTAS", "BARCELONA"),
    (40, "PRODUCCION", "BILBAO")
;

INSERT INTO employee (emp_no, Surname, position, dir, Start_date, salary, commission, Dept_no)
VALUES
    (7839, "REY", "President", NULL, '1991-11-17', 4100, NULL, 10),
    (7566, "JIMENEZ", "Director", 7839, '1991-04-02', 2900, NULL, 20),
    (7698, "NEGRO", "Director", 7839, '1991-05-01', 3005, NULL, 30),
    (7782, "CEREZO", "Director", 7839, '1991-06-09', 2885, NULL, 10),
    (7788, "GIL", "Analist", 7566, '1991-11-09', 3000, NULL, 20),
    (7902, "FERNANDEZ", "Analist", 7566, '1991-12-03', 3000, NULL, 20),
    (7369, "SANCHEZ", "Employee", 7902, '1990-12-17', 1040, NULL, 20),
    (7499, "ARROYO", "Seller", 7698, '1990-02-20', 1500, 390, 30),
    (7521, "SALA", "Seller", 7698, '1991-02-22', 1625, 650, 30),
    (7654, "MARTIN", "Seller", 7698, '1991-09-29', 1600, 1020, 30),
    (7844, "TOVAR", "Seller", 7698, '1991-09-08', 1350, 0, 30),
    (7876, "ALONSO", "Employee", 7788, '1991-09-23', 1430, NULL, 20),
    (7900, "JIMENO", "Employee", 7698, '1991-12-03', 1335, NULL, 30),
    (7934, "MUÑOZ", "Employee", 7782, '1992-01-23', 1690, NULL, 10)
;

SELECT * FROM employee;