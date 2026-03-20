Continue the project.

## Requirements:

1. Create REST Controllers:
   - CustomerController
   - AccountController

2. Use:
   - @RestController
   - @RequestMapping

3. Add Swagger annotations:
   - @Tag
   - @Operation
   - @ApiResponse

4. Endpoints:

Customer:
- POST /customers
- GET /customers/{id}
- GET /customers
- PUT /customers/{id}
- DELETE /customers/{id}

Account:
- POST /accounts
- GET /accounts/{id}
- GET /accounts/customer/{customerId}
- PUT /accounts/{id}
- DELETE /accounts/{id}

5. Use:
   - @Valid
   - proper HTTP status codes

## Output:
- Controller classes