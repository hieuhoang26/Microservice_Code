Continue the project.

## Database schema:

customer:

- customer_id (UUID, PK)
- name
- email
- mobile_number
- created_at
- created_by
- updated_at
- updated_by

accounts:

- account_number (UUID, PK)
- customer_id (FK)
- account_type
- branch_address
- created_at
- created_by
- updated_at
- updated_by

## Requirements:

1. Create Liquibase:
   - baseline-master.xml
   - V1\_\_create_customer.sql
   - V2\_\_create_accounts.sql
   - use <include>

2. Create JPA entities:
   - Customer
   - Account
   - relationship: OneToMany (Customer → Accounts)

3. Use:
   - UUID
   - BaseEntity inheritance
   - proper annotations (@Entity, @Table, @ManyToOne, etc.)

## Output:

- Liquibase files
- SQL files
- Entity classes
