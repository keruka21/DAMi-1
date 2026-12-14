DROP DATABASE factory;
CREATE DATABASE IF NOT EXISTS factory;
USE factory;

CREATE TABLE supplier (
    sup_code INT PRIMARY KEY CHECK (sup_code > 0),
    sup_name VARCHAR(80) NOT NULL UNIQUE,
    address VARCHAR(120) NOT NULL
);

CREATE TABLE raw_material (
    material_code INT PRIMARY KEY CHECK (material_code >= 0),
    material_name VARCHAR(80) NOT NULL,
    sup_code INT NOT NULL,
    CONSTRAINT fk_raw_material_supplier
        FOREIGN KEY (sup_code) REFERENCES supplier (sup_code)
        ON UPDATE CASCADE
);

CREATE TABLE component (
    comp_code CHAR(4) PRIMARY KEY,
    comp_name VARCHAR(80) NOT NULL,
    stock INT NOT NULL CHECK (stock >= 0),
    min_stock INT NOT NULL DEFAULT 5 CHECK (min_stock >= 0)
);

CREATE TABLE composition (
    upper_comp_code CHAR(4) NOT NULL,
    subcomp_code CHAR(4) NOT NULL,
    quantity INT NOT NULL DEFAULT 1 CHECK (quantity > 0),
    PRIMARY KEY (upper_comp_code, subcomp_code),
    CONSTRAINT fk_compositionmanufacture_upper
        FOREIGN KEY (upper_comp_code) REFERENCES component (comp_code)
        ON DELETE NO ACTION,
    CONSTRAINT fk_composition_sub
        FOREIGN KEY (subcomp_code) REFERENCES component (comp_code)
        ON DELETE NO ACTION
);

CREATE TABLE manufacture (
    comp_code CHAR(4) NOT NULL,
    material_code INT NOT NULL,
    PRIMARY KEY (comp_code, material_code),
    CONSTRAINT fk_manufacture_component
        FOREIGN KEY (comp_code) REFERENCES component (comp_code)
        ON DELETE NO ACTION,
    CONSTRAINT fk_manufacture_material
        FOREIGN KEY (material_code) REFERENCES raw_material (material_code)
        ON DELETE NO ACTION
);

INSERT INTO supplier (sup_code, sup_name, address) VALUES
    (1, 'Mimimimimi mimim', 'C/Mimimimi nº42'),
    (2, 'Acero Ibérico S.L.', 'Pol. Ind. Norte, C/ 12, Valencia'),
    (3, 'Plásticos del Sur', 'Ctra. A-7 km 34, Cádiz');

INSERT INTO raw_material (material_code, material_name, sup_code)
VALUES
    (1, 'Rolled steel',       1),
    (2, 'Extruded aluminum',  2),
    (3, 'Polypropylene',      3),
    (4, 'Electrolytic copper',2);


INSERT INTO component (comp_code, comp_name, stock, min_stock)
VALUES
    ('C001', 'Metal casing',       120, 10),
    ('C002', 'Side panel',          85,  5),
    ('C003', 'Complete assembly',    0,  5),
    ('C004', 'Sealing gasket',     500, 50);

INSERT INTO composition (upper_comp_code, subcomp_code, quantity)
VALUES
    ('C003', 'C001', 1),
    ('C003', 'C002', 2),
    ('C003', 'C004', 4);

INSERT INTO manufacture (comp_code, material_code)
VALUES
    ('C001', 1),
    ('C002', 2),
    ('C004', 3),
    ('C004', 4);   
