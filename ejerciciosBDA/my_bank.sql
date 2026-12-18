DROP DATABASE IF EXISTS my_bank;
CREATE DATABASE IF NOT EXISTS my_bank;
USE my_bank;

CREATE TABLE bank(
    bank_code INT PRIMARY KEY,
    bank_tax VARCHAR(15) NOT NULL,
    bank_name VARCHAR(50) NOT NULL,
    tax_domicile VARCHAR(100),
    town VARCHAR(50)
);

CREATE TABLE branch(
    bank_code INT NOT NULL,
    branch_code INT NOT NULL,
    branch_name VARCHAR(50) NOT NULL,
    branch_address VARCHAR(100),
    town VARCHAR(50),
    province VARCHAR(50),
    PRIMARY KEY (bank_code, branch_code)
);

CREATE TABLE account(
    bank_code INT,
    branch_code INT,
    account_no BIGINT,
    reg_date DATE,
    account_name VARCHAR(50),
    account_address VARCHAR(100),
    account_town VARCHAR(50),
    debit_balance DECIMAL(12,2),
    Credit_balance DECIMAL(12,2)
);