Continue the project.

## Requirements:

1. Repository:
   - CustomerRepository extends JpaRepository
   - AccountRepository extends JpaRepository

2. Service layer:
   - CustomerService
   - AccountService

3. Implement business logic:

Customer:

- createCustomer
- getById
- getAll
- update
- delete

Account:

- createAccount (validate customer exists)
- getById
- getByCustomerId
- update
- delete

4. Use:
   - @Transactional where needed
   - clean code
   - constructor injection

5. Throw custom exceptions when needed

## Output:

- Repository interfaces
- Service classes (interface + impl)
