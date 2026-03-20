Continue the project.

## Requirements:

1. Create custom exceptions:
   - ResourceNotFoundException
   - BadRequestException

2. Global exception handler:
   - @RestControllerAdvice
   - handle:
     - validation errors
     - not found
     - generic exception

3. All APIs must return:
   ApiResponse<T>

## Output:

- Exception classes
- GlobalExceptionHandler
