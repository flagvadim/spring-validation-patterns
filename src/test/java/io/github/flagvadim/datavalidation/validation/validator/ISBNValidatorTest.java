package io.github.flagvadim.datavalidation.validation.validator;

import io.github.flagvadim.datavalidation.validation.annotation.ValidISBN;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("ISBN Validator Tests")
class ISBNValidatorTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    @DisplayName("Should reject null ISBN when required")
    void testNullISBNWhenRequired() {
        TestDto dto = new TestDto(null);
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept null ISBN when not required")
    void testNullISBNWhenNotRequired() {
        TestDtoOptional dto = new TestDtoOptional(null);
        Set<ConstraintViolation<TestDtoOptional>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject blank ISBN when required")
    void testBlankISBNWhenRequired() {
        TestDto dto = new TestDto("   ");
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept blank ISBN when not required")
    void testBlankISBNWhenNotRequired() {
        TestDtoOptional dto = new TestDtoOptional("   ");
        Set<ConstraintViolation<TestDtoOptional>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    // Test DTOs
    record TestDto(@ValidISBN(required = true) String isbn) {
    }

    record TestDtoOptional(@ValidISBN(required = false) String isbn) {
    }
}