CREATE DATABASE factory
  CHARACTER SET utf8mb4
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
    CONSTRAINT fk_composition_upper
        FOREIGN KEY (upper_comp_code) REFERENCES component (comp_code)
        ON DELETE RESTRICT,
    CONSTRAINT fk_composition_sub
        FOREIGN KEY (subcomp_code) REFERENCES component (comp_code)
        ON DELETE RESTRICT
);

CREATE TABLE manufacture (
    comp_code CHAR(4) NOT NULL,
    material_code INT NOT NULL,
    PRIMARY KEY (comp_code, material_code),
    CONSTRAINT fk_manufacture_component
        FOREIGN KEY (comp_code) REFERENCES component (comp_code)
        ON DELETE RESTRICT,
    CONSTRAINT fk_manufacture_material
        FOREIGN KEY (material_code) REFERENCES raw_material (material_code)
        ON DELETE RESTRICT
);
