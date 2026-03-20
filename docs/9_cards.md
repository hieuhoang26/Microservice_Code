Continue the project.

## Database schema

cards:

- card_id (UUID, PK)
- mobile_number
- card_number
- card_type
- total_limit
- amount_used
- available_amount
- created_at
- created_by
- updated_at
- updated_by

## Requirements

1. Create Liquibase:
   - baseline-master.xml (include cards changelog)
   - V3\_\_create_cards.sql (or next version number)
   - use `<include>` in the master changelog

2. Create JPA entity:
   - Card
   - extends BaseEntity
   - use:
     - `@Entity`
     - `@Table(name = "cards")`
     - `@Id`
     - `@Column(...)`
   - use `UUID` for `cardId`

3. Create DTOs:
   - CardRequest
   - CardResponse
   - Use validation:
     - `@NotNull`
     - `@Size`
     - (optional `@Pattern` for mobile number)

4. Create MapStruct mapper:
   - CardMapper
   - Map:
     - Request → Entity (ignore audit fields)
     - Entity → Response

5. Repository:
   - CardRepository extends `JpaRepository<Card, UUID>`

6. Service layer:
   - CardService (interface)
   - CardServiceImpl (implementation)
   - Methods:
     - `createCard`
     - `getById`
     - `getAll` (with pagination/sorting support)
     - `update`
     - `delete`
   - Use:
     - `@Transactional` for mutating methods
     - constructor injection
     - throw `ResourceNotFoundException` / `BadRequestException` where appropriate

7. Controller:
   - CardController
   - Endpoints:
     - POST `/cards`
     - GET `/cards/{id}`
     - GET `/cards` (supports pagination/sorting)
     - PUT `/cards/{id}`
     - DELETE `/cards/{id}`
   - Use:
     - `@RestController`
     - `@RequestMapping("/cards")`
     - Swagger annotations:
       - `@Tag`
       - `@Operation`
     - `@Valid` on request bodies
     - Return `ApiResponse<T>`

## Output

- Liquibase files
- SQL file for cards
- Card entity class
- Card DTO classes
- Card mapper interface
- Card repository interface
- Card service interface + implementation
- Card controller class
