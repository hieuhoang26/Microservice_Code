You are a senior Java backend engineer.

Create a production-ready Spring Boot project with the following stack:

- Java 17+
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Liquibase
- MapStruct
- Lombok
- Springdoc OpenAPI

## Requirements

1. Generate full project structure:
   - controller
   - service
   - repository
   - entity
   - dto
   - mapper
   - exception
   - common

2. Create base configuration:
   - application.yml (PostgreSQL config + Liquibase config)
   - main class
   - pom.xml with all dependencies

3. Add BaseEntity class:
   - createdAt
   - createdBy
   - updatedAt
   - updatedBy

4. Add ApiResponse<T> generic response wrapper

5. Configure Swagger (Springdoc OpenAPI)

## Output:

- Folder structure
- pom.xml
- application.yml
- BaseEntity
- ApiResponse
