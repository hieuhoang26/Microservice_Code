-- liquibase formatted sql

-- changeset author:create_loans
CREATE TABLE loans (
    loan_id UUID PRIMARY KEY,
    mobile_number VARCHAR(20) NOT NULL,
    loan_number VARCHAR(100) NOT NULL,
    loan_type VARCHAR(100) NOT NULL,
    total_loan BIGINT NOT NULL,
    amount_paid BIGINT NOT NULL,
    outstanding_amount BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL,
    created_by VARCHAR(255),
    updated_at TIMESTAMP,
    updated_by VARCHAR(255)
);
