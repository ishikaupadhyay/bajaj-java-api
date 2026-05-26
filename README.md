# BFHL REST API - Spring Boot

A RESTful API built with Spring Boot that processes mixed data arrays containing numbers, alphabets, and special characters. The API categorizes, computes, and transforms the input data and returns a structured JSON response.

## Tech Stack

- **Java 17**
- **Spring Boot 3.2.5**
- **Maven** – Build & dependency management
- **JUnit 5 + MockMvc** – Testing

## Project Structure

```
src/main/java/com/bajaj/
├── BajajApplication.java              # Main Spring Boot Application
├── controller/
│   └── BFHLController.java            # REST Controller (POST /bfhl)
├── dto/
│   ├── RequestDTO.java                # Request body DTO
│   └── ResponseDTO.java              # Response body DTO
└── service/
    ├── BFHLService.java               # Service interface
    └── impl/
        └── BFHLServiceImpl.java       # Service implementation with business logic
```

## How to Run

### Prerequisites
- Java 17+
- Maven 3.8+

### Build & Run

```bash
# Build the project (includes running tests)
mvn clean install

# Run the application
mvn spring-boot:run
```

The API will start on **http://localhost:8080**.

## API Endpoints

### POST `/bfhl`

Processes an array of mixed data elements.

### Sample Request

```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

### Sample Response

```json
{
  "is_success": true,
  "user_id": "ishika_upadhyay_13082005",
  "email": "ishikaupadhyay230142@acropolis.in",
  "roll_number": "0827CD231039",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

## Processing Logic

| Field                | Description                                                                 |
|----------------------|-----------------------------------------------------------------------------|
| `odd_numbers`        | Numeric strings whose value is odd                                          |
| `even_numbers`       | Numeric strings whose value is even                                         |
| `alphabets`          | Elements containing only letters, converted to uppercase                    |
| `special_characters` | Non-alphanumeric elements                                                   |
| `sum`                | Sum of all numeric values, returned as a string                             |
| `concat_string`      | All alphabet characters extracted, reversed, then alternating caps applied  |

## Running Tests

```bash
mvn test
```

## Author

- **Ishika Upadhyay**
- Roll Number: 0827CD231039
- Email: ishikaupadhyay230142@acropolis.in
