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
     (7839, "REY", "President", NULL, '17/11/1991', 4100, NULL, 10),
    (7369, "SANCHEZ", "Employee", 7902, '17/12/1990', 1040, NULL, 20),
    (7499, "ARROYO", "Seller", 7698, '20/02/1990', 1500, 390, 30),
    (7521, "SALA", "Seller", 7698, '22/02/1991', 1625, 650, 30),
    (7566, "JIMENEZ", "Director", 7839, '02/04/1991', 2900, NULL, 20),
    (7654, "MARTIN", "Seller", 7698, '29/09/1991', 1600, 1020, 30),
    (7698, "NEGRO", "Director", 7839, '01/05/1991', 3005, NULL, 30),
    (7782, "CEREZO", "Director", 7839, '09/06/1991', 2885, NULL, 10),
    (7788, "GIL", "Analist", 7566, '09/11/1991', 3000, NULL, 20),
    (7844, "TOVAR", "Seller", 7698, '08/09/1991', 1350, 0, 30),
    (7876, "ALONSO", "Employee", 7788, '23/09/1991', 1430, NULL, 20),
    (7900, "JIMENO", "Employee", 7698, '03/12/1991', 1335, NULL, 30),
    (7902, "FERNANDEZ", "Analist", 7566, '03/12/1991', 3000, NULL, 20),
    (7934, "MUÑOZ", "Employee", 7782, '23/01/1992', 1690, NULL, 10)
;

