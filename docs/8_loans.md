Continue the project.

## Database schema

loans:

- loan_id (UUID, PK)
- mobile_number
- loan_number
- loan_type
- total_loan
- amount_paid
- outstanding_amount
- created_at
- created_by
- updated_at
- updated_by

## Requirements

1. Create Liquibase:
   - baseline-master.xml (include loans changelog)
   - V3\_\_create_loans.sql (or next version number)
   - use `<include>` in the master changelog

2. Create JPA entity:
   - Loan
   - extends BaseEntity
   - use:
     - `@Entity`
     - `@Table(name = "loans")`
     - `@Id`
     - `@Column(...)`
   - use `UUID` for `loanId`

3. Create DTOs:
   - LoanRequest
   - LoanResponse
   - Use validation:
     - `@NotNull`
     - `@Size`
     - (optional `@Pattern` for mobile number)

4. Create MapStruct mapper:
   - LoanMapper
   - Map:
     - Request → Entity (ignore audit fields)
     - Entity → Response

5. Repository:
   - LoanRepository extends `JpaRepository<Loan, UUID>`

6. Service layer:
   - LoanService (interface)
   - LoanServiceImpl (implementation)
   - Methods:
     - `createLoan`
     - `getById`
     - `getAll` (with pagination/sorting support)
     - `update`
     - `delete`
   - Use:
     - `@Transactional` for mutating methods
     - constructor injection
     - throw `ResourceNotFoundException` / `BadRequestException` where appropriate

7. Controller:
   - LoanController
   - Endpoints:
     - POST `/loans`
     - GET `/loans/{id}`
     - GET `/loans` (supports pagination/sorting)
     - PUT `/loans/{id}`
     - DELETE `/loans/{id}`
   - Use:
     - `@RestController`
     - `@RequestMapping("/loans")`
     - Swagger annotations:
       - `@Tag`
       - `@Operation`
     - `@Valid` on request bodies
     - Return `ApiResponse<T>`

## Output

- Liquibase files
- SQL file for loans
- Loan entity class
- Loan DTO classes
- Loan mapper interface
- Loan repository interface
- Loan service interface + implementation
- Loan controller class
