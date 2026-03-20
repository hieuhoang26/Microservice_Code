-- liquibase formatted sql

-- changeset author:create_cards
CREATE TABLE cards (
    card_id UUID PRIMARY KEY,
    mobile_number VARCHAR(20) NOT NULL,
    card_number VARCHAR(100) NOT NULL,
    card_type VARCHAR(100) NOT NULL,
    total_limit BIGINT NOT NULL,
    amount_used BIGINT NOT NULL,
    available_amount BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL,
    created_by VARCHAR(255),
    updated_at TIMESTAMP,
    updated_by VARCHAR(255)
);
