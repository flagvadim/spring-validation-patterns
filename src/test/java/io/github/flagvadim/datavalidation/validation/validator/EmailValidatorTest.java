package io.github.flagvadim.datavalidation.validation.validator;

import io.github.flagvadim.datavalidation.validation.annotation.ValidEmail;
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

@DisplayName("Email Validator Tests")
class EmailValidatorTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    @DisplayName("Should accept valid standard email")
    void testValidEmail() {
        TestDto dto = new TestDto("user@example.com");
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject email exceeding max length")
    void testEmailTooLong() {
        // Create 101-character email (exceeds max of 100)
        String longEmail = "a".repeat(90) + "@example.com"; // 103 chars total
        TestDto dto = new TestDto(longEmail);
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject null email when required")
    void testNullEmailWhenRequired() {
        TestDto dto = new TestDto(null);
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept null email when not required")
    void testNullEmailWhenNotRequired() {
        TestDtoOptional dto = new TestDtoOptional(null);
        Set<ConstraintViolation<TestDtoOptional>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject blank email when required")
    void testBlankEmailWhenRequired() {
        TestDto dto = new TestDto("   ");
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept blank email when not required")
    void testBlankEmailWhenNotRequired() {
        TestDtoOptional dto = new TestDtoOptional("   ");
        Set<ConstraintViolation<TestDtoOptional>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept email with whitespace (trimmed automatically)")
    void testEmailWithWhitespace() {
        TestDto dto = new TestDto(" user@example.com ");
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    // Test DTOs
    record TestDto(@ValidEmail(required = true) String email) {
    }

    record TestDtoOptional(@ValidEmail(required = false) String email) {
    }
}
