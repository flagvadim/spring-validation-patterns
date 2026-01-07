# Spring Boot Data Validation Patterns

A practical reference for implementing clean data validation in Spring Boot applications. If your services are cluttered with validation if-statements and you're looking for a better approach, this project demonstrates how you can structure validation in a better way.
## Table of Contents

- [Validation Patterns](#validation-patterns)
  - [1. Validate at controller and service layers](#1-validate-at-controller-and-service-layers)
  - [2. Keep entities free of validation annotations](#2-keep-entities-free-of-validation-annotations)
  - [3. Build custom validators for domain-specific rules](#3-build-custom-validators-for-domain-specific-rules)
  - [4. Separate database checks into dedicated checkers](#4-separate-database-checks-into-dedicated-checkers)
  - [5. Use class-level validation for multi-field rules](#5-use-class-level-validation-for-multi-field-rules)
  - [6. Use validation groups](#6-use-validation-groups)
  - [7. Support multiple languages](#7-support-multiple-languages)
  - [8. Centralize validation constants](#8-centralize-validation-constants)
- [Project Structure](#project-structure)
- [Simplified for learning](#simplified-for-learning)
- [Contributing](#contributing)


## Validation Patterns

### 1. Validate at controller and service layers

Controllers aren't always the only entry point to your services. Scheduled jobs, message listeners, or other services might call your business logic directly. Add validation at both layers to catch invalid data regardless of where it comes from:

```java
@RestController
@Validated  // Enable method-level validation
public class AuthorController {
    @PostMapping
    public ResponseEntity<AuthorResponse> createAuthor(
            @Validated(OnCreate.class) @RequestBody AuthorRequest request) {
        // Validation happens automatically before this code runs
    }
}
```
```java
@Service
@Validated  // Protect service methods directly
public class AuthorService {
    public AuthorResponse updateAuthor(@ValidEntityId Long id, @Valid AuthorRequest request) {
        // Validation runs even when called from background jobs
    }
}
```

### 2. Keep entities free of validation annotations

Entities represent your database schema. They shouldn't care about API validation rules, which change depending on the operation—creating a record needs all required fields, but updates often allow partial data. Your entity structure stays constant regardless of these varying requirements.

```java
// Entity - only persistence annotations
@Entity
public class Author {
    @Column(nullable = false, length = EMAIL_MAX_LENGTH)
    private String email;  // No @ValidEmail here
}
```

### 3. Build custom validators for domain-specific rules

Standard annotations like `@Email` and `@Size` handle common cases. Create custom validators when your domain has specific requirements that standard annotations can't express.

Some examples:

- [`ValidPersonName`](src/main/java/io/github/flagvadim/datavalidation/validation/annotation/ValidPersonName.java:1) - supports international characters, hyphens, and apostrophes that appear in real names
- [`ValidPublicationYear`](src/main/java/io/github/flagvadim/datavalidation/validation/annotation/ValidPublicationYear.java:1) - rejects future years and unrealistic historical dates

### 4. Separate database checks into dedicated checkers

Some validations require database access to check uniqueness or existence. Standard validators can't handle these because they lack transaction context and repository access. Move database checks into dedicated checker classes:

```java
@Service
@Validated
public class AuthorService {
    private final EmailUniquenessChecker emailChecker;
    
    public AuthorResponse createAuthor(@Valid AuthorRequest request) {
        emailChecker.validateForCreate(request.email());  // Database check
        // Author creation continues
    }
    
    public AuthorResponse updateAuthor(@ValidEntityId Long id, @Valid AuthorRequest request) {
        Author author = getAuthorOrThrow(id);
        emailChecker.validateForUpdate(request.email(), author.getEmail(), id);
        // Update continues
    }
}
```

The checker handles both create and update scenarios differently. For updates, it allows the same email if it belongs to the entity being updated. See [`EmailUniquenessChecker`](src/main/java/io/github/flagvadim/datavalidation/validation/checker/EmailUniquenessChecker.java:1) for the implementation.

### 5. Use class-level validation for multi-field rules

Field-level annotations only see their own field. When validation logic depends on multiple fields working together, move to class-level validation:

```java
@ValidBookSearch  // Ensures at least one search criterion is provided
public record BookSearchQuery(
    @Size(max = BOOK_SEARCH_TITLE_MAX_LENGTH) String title,
    @ValidPublicationYear(required = false) Integer startYear,
    @ValidPublicationYear(required = false) Integer endYear
) {}
```

Implementation: [`BookSearchQuery`](src/main/java/io/github/flagvadim/datavalidation/dto/BookSearchQuery.java:9-10), [`BookSearchValidator`](src/main/java/io/github/flagvadim/datavalidation/validation/validator/BookSearchValidator.java:1)

### 6. Use validation groups

Create and update operations often need different validation rules. Validation groups let you express these differences in a single DTO:

```java
// Define groups
public interface OnCreate {}
public interface OnUpdate {}

// Apply different rules to the same DTO
public record BookRequest(
    @ValidISBN(groups = OnCreate.class)  // Required for creation
    @ValidISBN(required = false, groups = OnUpdate.class)  // Optional for updates
    String isbn,
    
    @ValidEntityId(groups = OnCreate.class)  // Only needed when creating
    Long authorId
) {}

// Activate specific validation rules in each endpoint
@PostMapping
public ResponseEntity<BookResponse> createBook(
        @Validated(OnCreate.class) @RequestBody BookRequest request) {
    // OnCreate rules apply
}

@PutMapping("/{id}")
public ResponseEntity<BookResponse> updateBook(
        @PathVariable Long id,
        @Validated(OnUpdate.class) @RequestBody BookRequest request) {
    // OnUpdate rules apply
}
```

Full example: [`BookRequest`](src/main/java/io/github/flagvadim/datavalidation/dto/BookRequest.java:15-31)

### 7. Support multiple languages

When providing an API for users speaking different languages, return validation errors in the user's language by using message keys and resource bundles:

```java
// Define message keys as constants
public static final String EMAIL_INVALID = "{validation.email.invalid}";

// Reference in annotations
@ValidEmail(message = ValidationMessages.EMAIL_INVALID)
String email;
```

Provide translations in `ValidationMessages.properties` (default English) and locale-specific files like `ValidationMessages_de.properties` (German). Spring's `MessageSource` handles the language selection based on the `Accept-Language` header.

### 8. Centralize validation constants

Keep validation rules and database column definitions synchronized by storing all constraints in one location:

```java
// ValidationConstraints.java - field length limits
public static final int PERSON_NAME_MAX_LENGTH = 50;
public static final int EMAIL_MAX_LENGTH = 100;

// ValidationPatterns.java - regex patterns
public static final String PERSON_NAME = "^[\\p{L}\\s'-]+$";

// Use in entity
@Column(nullable = false, length = PERSON_NAME_MAX_LENGTH)
private String firstName;

// Use in validator
@Pattern(regexp = ValidationPatterns.PERSON_NAME)
```

See [`ValidationConstraints.java`](src/main/java/io/github/flagvadim/datavalidation/validation/ValidationConstraints.java:1) and [`ValidationPatterns.java`](src/main/java/io/github/flagvadim/datavalidation/validation/ValidationPatterns.java:1)

## Project Structure

```
src/main/java/io/github/flagvadim/datavalidation/
├── config/              # Spring configuration
├── controller/          # REST controllers with validation
├── dto/                 # Request/response DTOs with validation rules
├── entity/              # JPA entities
├── exception/           # Custom exception hierarchy
│   ├── duplicate/       # Duplicate resource exceptions
│   ├── handler/         # Global exception handler for consistent error responses
│   ├── notfound/        # Resource not found exceptions
│   └── response/        # Error response structures
├── mapper/              # MapStruct entity-DTO converters
├── repository/          # Spring Data JPA repositories
├── service/             # Business logic with validation
├── util/                # Message resolution utilities
└── validation/          # Validation framework
    ├── annotation/      # Custom validation annotations
    ├── checker/         # Service-layer database validation
    ├── group/           # Validation groups
    └── validator/       # Annotation validator implementations

src/main/resources/
├── application.properties
├── ValidationMessages.properties       # English messages
└── ValidationMessages_de.properties    # German messages
```

## Simplified for learning

This project focuses on validation patterns, so some production concerns are intentionally omitted or simplified:

- No authentication or authorization.
- No logging.
- No transaction management.
- In-memory H2.

## Contributing

Found a better approach to validation? Have suggestions? Open an issue or submit a pull request.
