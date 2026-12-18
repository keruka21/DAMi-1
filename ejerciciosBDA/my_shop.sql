DROP DATABASE IF EXISTS my_shop;
CREATE DATABASE IF NOT EXISTS my_shop;
USE my_shop;

CREATE TABLE offices(
    office INT PRIMARY KEY,
    city VARCHAR(15),
    region VARCHAR(10),
    address INT,
    objective INT,
    sales INT
);

CREATE TABLE employee(
    employee_no INT PRIMARY KEY,
    name VARCHAR(20),
    age INT CHECK(age BETWEEN 18 AND 70),
    office INT,
    position VARCHAR(15),
    contract DATE,
    boss INT,
    share INT,
    sales INT,
    FOREIGN KEY (office) REFERENCES offices(office),
    FOREIGN KEY (boss) REFERENCES employee(employee_no)
);

CREATE TABLE clients(
    client_no INT PRIMARY KEY,
    name VARCHAR(20),
    employee_no INT,
    credit_limit INT,
    FOREIGN KEY (employee_no) REFERENCES employee(employee_no)
);

CREATE TABLE product(
    fab_id VARCHAR(10) NOT NULL,
    product_id VARCHAR(15) NOT NULL,
    description VARCHAR(20) NOT NULL,
    price INT CHECK (price > 0),
    stock INT CHECK (stock > 0),
    PRIMARY KEY (fab_id, product_id)
);

CREATE TABLE orders(
    code INT PRIMARY KEY,
    order_no INT NOT NULL,
    order_date DATE,
    client_no INT NOT NULL,
    employee_no INT NOT NULL,
    fab_id VARCHAR(10) NOT NULL,
    product_id VARCHAR(15) NOT NULL,
    Quantity INT,
    FOREIGN KEY (client_no) REFERENCES clients(client_no),
    FOREIGN KEY (employee_no) REFERENCES employee(employee_no),
    FOREIGN KEY (fab_id, product_id) REFERENCES product(fab_id, product_id)
);

INSERT INTO offices
VALUES
    (11, 'Valencia', 'este', 106, 575000, 693000),
    (12, 'Alicante', 'este', 104, 800000, 693000),
    (13, 'Castellón', 'este', 105, 350000, 693000),
    (21, 'Badajoz', 'oeste', 108, 725000, 693000),
    (22, 'A Coruña', 'oeste', 108, 300000, 693000),
    (23, 'Madrid', 'centro', 108, NULL, 693000),
    (24, 'Madrid', 'centro', NULL, 250000, 693000),
    (26, 'Pamplona', 'norte', NULL, NULL, 693000),
    (28, 'Valencia', 'este', NULL, 900000, 693000)
;

INSERT INTO employee
VALUES
    (106, 'Luis Antonio', 52, 11, 'dir general', '1988-06-14', NULL, 275000, 299000),
    (104, 'José González', 33, 12, 'dir ventas', '1987-05-19', 106, 200000, 143000),
    (108, 'Ana Bustamante', 62, 21, 'dir ventas', '1989-08-12', 106, 350000, 361000),
    (101, 'Antonio Viguer', 45, 12, 'representante', '1986-10-20', 104, 300000, 305000),
    (102, 'Álvaro Jaunes', 48, 21, 'representante', '1986-10-10', 108, 350000, 474000),
    (103, 'Juan Rovira', 29, 12, 'representante', '1987-03-01', 104, 275000, 286000),
    (105, 'Vicente Pantalla', 37, 13, 'representante', '1988-02-12', 104, 350000, 368000),
    (107, 'Jorge Gutiérrez', 49, 22, 'representante', '1988-11-14', 108, 300000, 186000),
    (109, 'María Sunta', 31, 11, 'representante', '1989-10-12', 106, 300000, 392000),
    (110, 'Juan Víctor', 41, 13, 'representante', '1990-10-13', 104, NULL, 76000)
;   


INSERT INTO clients
VALUES
    (2101, 'Luis García Antón', 106, 65000),
    (2102, 'Álvaro Rodríguez', 101, 65000),
    (2103, 'Jaime Llorens', 105, 50000),
    (2105, 'Antonio Canales', 101, 45000),
    (2106, 'Juan Suárez', 102, 65000),
    (2107, 'Julián López', 110, 35000),
    (2108, 'Julia Antequera', 109, 55000),
    (2109, 'Alberto Juanes', 103, 25000),
    (2111, 'Cristóbal García', 103, 50000),
    (2112, 'María Silva', 108, 50000),
    (2113, 'Luisa Maron', 104, 20000),
    (2114, 'Cristina Bulin', 102, 20000),
    (2115, 'Vicente Martínez', 101, 20000),
    (2117, 'Carlos Tena', 106, 35000),
    (2118, 'Junípero Alvarez', 108, 60000),
    (2119, 'Salomón Bueno', 109, 25000),
    (2120, 'Juan Malo', 102, 50000),
    (2121, 'Vicente Ríos', 103, 45000),
    (2122, 'José Marchante', 105, 30000),
    (2123, 'José Libros', 102, 40000),
    (2124, 'Juan Bolto', 107, 40000)
;

INSERT INTO product
VALUES
    ('aci', '41001', 'arandela', 58, 277),
    ('aci', '41002', 'bisagra', 80, 167),
    ('aci', '41003', 'art t3', 112, 207),
    ('aci', '41004', 'art t4', 123, 139),
    ('aci', '4100x', 'junta', 26, 37),
    ('aci', '4100y', 'extractor', 2888, 25),
    ('aci', '4100z', 'mont', 2625, 28),
    ('bic', '41003', 'manivela', 652, 3),
    ('bic', '41089', 'rodamiento', 225, 78),
    ('bic', '41672', 'plato', 180, /* 0 */ 6),
    ('fea', '112', 'cubo', 148, 115),
    ('fea', '114', 'cubo', 243, 15),
    ('inm', '773c', 'reostato', 975, 28),
    ('inm', '775c', 'reostato 2', 1425, 5),
    ('inm', '779c', 'reostato 3', 1875, /* 0 */ 6),
    ('inm', '887h', 'caja clavos', 54, 223),
    ('inm', '887p', 'perno', 25, 24),
    ('inm', '887x', 'manivela', 475, 32),
    ('qsa', 'xk47', 'red', 355, 38),
    ('qsa', 'xk48', 'red', 134, 203),
    ('qsa', 'xk48a', 'red', 117, 37),
    ('rei', '2a44g', 'pas', 350, 14),
    ('rei', '2a44l', 'bomba l', 4500, 12),
    ('rei', '2a44r', 'bomba r', 4500, 12),
    ('rei', '2a45c', 'junta', 79, 210)
;

INSERT INTO orders
VALUES
    (1, 110036, '1997-01-02', 2107, 110, 'aci', '4100z', 9),
    (2, 110036, '1997-01-02', 2117, 106, 'rei', '2a44l', 7),
    (3, 112963, '1997-05-10', 2103, 105, 'aci', '41004', 28),
    (4, 112968, '1990-01-11', 2102, 101, 'aci', '41004', 34),
    (5, 112975, '1997-02-11', 2111, 103, 'rei', '2a44g', 6),
    (6, 112979, '1989-10-12', 2114, 108, 'aci', '4100z', 6),
    (7, 112983, '1997-05-10', 2103, 105, 'aci', '41004', 6),
    (8, 112987, '1997-01-01', 2103, 105, 'aci', '4100y', 11),
    (9, 112989, '1997-12-10', 2101, 106, 'fea', '114', 6),
    (10, 112992, '1990-04-15', 2118, 108, 'aci', '41002', 10),
    (11, 112993, '1997-03-10', 2106, 102, 'rei', '2a45c', 24),
    (12, 112997, '1997-04-04', 2124, 107, 'bic', '41003', 1),
    (13, 113003, '1997-02-05', 2108, 109, 'inm', '779c', 3),
    (14, 113007, '1997-01-01', 2112, 108, 'inm', '773c', 3),
    (15, 113012, '1997-05-05', 2111, 105, 'aci', '41003', 25),
    (16, 113013, '1997-08-06', 2118, 108, 'bic', '41003', 1),
    (17, 113024, '1997-07-04', 2114, 108, 'qsa', 'xk47', 20),
    (18, 113027, '1997-02-05', 2103, 105, 'aci', '41002', 54),
    (19, 113034, '1997-11-05', 2107, 110, 'rei', '2a45c', 8),
    (20, 113042, '1997-01-01', 2113, 101, 'rei', '2a44r', 5),
    (21, 113045, '1997-07-02', 2112, 108, 'rei', '2a44r', 10),
    (22, 113048, '1997-02-02', 2120, 102, 'inm', '779c', 2),
    (23, 113049, '1997-04-04', 2118, 108, 'qsa', 'xk47', 2),
    (24, 113051, '1997-07-06', 2118, 108, 'qsa', 'xk47', 4),
    (25, 113055, '1997-04-01', 2108, 101, 'aci', '4100x', 6),
    (26, 113057, '1997-11-01', 2111, 103, 'aci', '4100x', 24),
    (27, 113058, '1989-07-04', 2107, 109, 'fea', '112', 10),
    (28, 113062, '1997-07-04', 2124, 107, 'bic', '41003', 10),
    (29, 113065, '1997-06-03', 2106, 102, 'qsa', 'xk47', 6),
    (30, 113069, '1997-08-01', 2109, 107, 'inm', '773c', 22)
;
  
SELECT * FROM orders;