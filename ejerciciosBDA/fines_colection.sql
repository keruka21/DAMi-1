DROP DATABASE fines_collection;
CREATE DATABASE fines_collection;
USE fines_collection;

CREATE TABLE vehicle (
    plate_no CHAR(7) PRIMARY KEY,
    make_model VARCHAR(30) NOT NULL,
    tax DOUBLE NOT NULL DEFAULT 50 CHECK (tax >= 10)
);

CREATE TABLE police (
    police_code CHAR(5) PRIMARY KEY,
    police_officer_code CHAR(5),
    name VARCHAR(30) NOT NULL,
    FOREIGN KEY (police_officer_code)
        REFERENCES police (police_code)
);

CREATE TABLE fine (
    fine_no INT AUTO_INCREMENT PRIMARY KEY,
    police_code CHAR(5) NOT NULL,
    plate_no CHAR(7) NOT NULL,
    fine_date DATE NOT NULL DEFAULT (CURRENT_DATE),
    place VARCHAR(20) NOT NULL,
    amount DECIMAL(5,2) NOT NULL CHECK (amount >= 15 AND amount <= 600),
    description VARCHAR(50) NOT NULL,
    paid BOOLEAN NOT NULL DEFAULT FALSE,
    FOREIGN KEY (police_code)
        REFERENCES police (police_code),
    FOREIGN KEY (plate_no)
        REFERENCES vehicle (plate_no)
);

INSERT INTO vehicle (plate_no, make_model, tax)
VALUES
    ("0001ZZZ", "Nissan Patrol", 90.00),
    ("0654BBC",	"Mercedes 300D", 110.00),
    ("0001GGG",	"Ford Fiesta 1.1", 48.80),
    ("0120BTT",	"Citroen AX", 61.35),
    ("9788KDD",	"Opel Astra", 75.50);

INSERT INTO police (police_code, police_officer_code, name)
VALUES
    ("GU005", NULL, "Javier Valle Soler"),
    ("GU002", "GU005", "María Alcázar Sol"),
    ("GU001", "GU002", "Miguel Gil Romero"),
    ("GU003", "GU002", "Carlos Siles Bezue"),
    ("GU004", "GU002", "Emilio Gil Pérez");

ALTER TABLE vehicle
    MODIFY tax DOUBLE;

DELETE FROM vehicle WHERE plate_no = "0001ZZZ";

ALTER TABLE police
    ADD police_station ENUM("Bilbo", "Getxo");


-- 1. Eliminar la FK que referencia vehicle(plate_no)
-- ALTER TABLE fine DROP FOREIGN KEY fine_ibfk_2;

-- 2. Ahora sí, cambiar el tipo
-- ALTER TABLE fine MODIFY plate_no INT CHECK (plate_no > 0);

-- 3. (Opcional) Re-crear la FK — solo si vehicle.plate_no también se cambia a INT
-- ALTER TABLE fine
--  ADD CONSTRAINT fk_fine_plate
--  FOREIGN KEY (plate_no) REFERENCES vehicle (plate_no);   


ALTER TABLE fine
    MODIFY description VARCHAR(100) NOT NULL;

SELECT * FROM police;
