-- liquibase formatted sql

-- changeset author:create_accounts
CREATE TABLE accounts (
    account_number UUID PRIMARY KEY,
    customer_id UUID NOT NULL,
    account_type VARCHAR(100) NOT NULL,
    branch_address VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    created_by VARCHAR(255),
    updated_at TIMESTAMP,
    updated_by VARCHAR(255),
    CONSTRAINT fk_customer FOREIGN KEY (customer_id) REFERENCES customer(customer_id)
);
