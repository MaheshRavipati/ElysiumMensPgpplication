# Project Overview: Mens PG App

## 1. **Project Structure**
The project follows the standard Spring Boot structure:

```
Mens-PG-App/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── elysiumMensPg/Mens/PG/App/
│   │   │       ├── controllers/       # REST Controllers
│   │   │       ├── DTO/               # Data Transfer Objects
│   │   │       ├── Entity/            # JPA Entities
│   │   │       ├── ExceptionHandling/ # Custom Exceptions and Handlers
│   │   │       ├── Mapper/            # Mapping Logic
│   │   │       ├── repository/        # Data Access Layer
│   │   │       ├── service/           # Business Logic Layer
│   │   │       └── MensPgAppApplication.java # Main Application
│   │   └── resources/
│   │       ├── application.properties # Configuration
│   │       ├── static/                # Static Resources
│   │       └── templates/             # Templates (if using Thymeleaf)
├── pom.xml                            # Maven Configuration
```

---

## 2. **Flow of the Application**

### **a. Entry Point**
- The application starts with `MensPgAppApplication.java`, annotated with `@SpringBootApplication`, which:
  - Enables component scanning.
  - Configures Spring Boot defaults.
  - Starts the embedded server.

### **b. Controller Layer**
- REST endpoints are defined in the `controllers` package.
- Example: `GuestController.java` handles HTTP requests related to guests.
  - `@RestController`: Marks the class as a REST controller.
  - `@RequestMapping`: Maps HTTP requests to handler methods.

### **c. Service Layer**
- Business logic resides in the `service` package.
- Example: `guestServiceImpl.java` implements the `guestService` interface.
  - `@Service`: Marks the class as a service component.

### **d. Repository Layer**
- Data access logic is in the `repository` package.
- Example: `GuestRepository.java` extends `JpaRepository` to interact with the database.
  - `@Repository`: Marks the interface as a repository.

### **e. Entity Layer**
- JPA entities are in the `Entity` package.
- Example: `Guest.java` represents the `guest` table in the database.
  - `@Entity`: Marks the class as a JPA entity.
  - `@Table`: Specifies the table name.
  - `@Column`: Maps fields to table columns.

### **f. DTO Layer**
- Data Transfer Objects (DTOs) are in the `DTO` package.
- Example: `GuestDTO.java` is used to transfer data between layers.

### **g. Mapper Layer**
- Mapping logic between DTOs and entities is in the `Mapper` package.
- Example: `GuestMapper.java` maps `Guest` to `GuestDTO` and vice versa.

---

## 3. **Exception Handling**

### **a. Custom Exceptions**
- Example: `GuestNotFoundException.java` is a custom exception.
  - Thrown when a guest is not found.

### **b. Global Exception Handler**
- `GlobalExceptionHandler.java` handles exceptions globally.
  - `@ControllerAdvice`: Marks the class as a global exception handler.
  - `@ExceptionHandler`: Specifies the exception to handle.

#### Example:
```java
@ExceptionHandler(GuestNotFoundException.class)
public ResponseEntity<ErrorResponse> handleGuestNotFoundException(GuestNotFoundException ex) {
    ErrorResponse error = new ErrorResponse(
        LocalDateTime.now(),
        HttpStatus.NOT_FOUND.value(),
        ex.getMessage()
    );
    return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
}
```
- **How it works:**
  - When `GuestNotFoundException` is thrown, this method is invoked.
  - An `ErrorResponse` object is created and returned with the appropriate HTTP status.

### **c. ErrorResponse Class**
- Represents the structure of error responses.
- Example:
```java
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String message;

    public ErrorResponse(LocalDateTime timestamp, int status, String message) {
        this.timestamp = timestamp;
        this.status = status;
        this.message = message;
    }
}
```

---

## 4. **Annotations and Their Roles**

### **Spring Annotations**
- `@SpringBootApplication`: Entry point for Spring Boot applications.
- `@RestController`: Marks a class as a REST controller.
- `@Service`: Marks a class as a service component.
- `@Repository`: Marks a class as a repository.
- `@Entity`: Marks a class as a JPA entity.
- `@ControllerAdvice`: Handles exceptions globally.
- `@ExceptionHandler`: Handles specific exceptions.

### **JPA Annotations**
- `@Entity`: Maps a class to a database table.
- `@Table`: Specifies the table name.
- `@Column`: Maps a field to a table column.
- `@Id`: Marks the primary key.
- `@GeneratedValue`: Specifies how the primary key is generated.

### **Validation Annotations**
- `@NotBlank`: Ensures a field is not null or empty.
- `@Email`: Validates email format.
- `@Digits`: Validates numeric values.

---

## 5. **Technologies Used**
- **Spring Boot**: Framework for building Java applications.
- **Spring Data JPA**: Simplifies database interactions.
- **Lombok**: Reduces boilerplate code.
- **MySQL**: Database for storing data.

---

## 6. **How to Run the Project**
1. Ensure MySQL is running and the database is configured in `application.properties`.
2. Build the project using Maven:
   ```cmd
   mvn clean install
   ```
3. Run the application:
   ```cmd
   mvn spring-boot:run
   ```
4. Access the application at `http://localhost:8080`.

---

This documentation provides a clear understanding of the project structure, flow, and key components. You can use this as a reference for future projects.
