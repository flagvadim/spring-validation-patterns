package io.github.flagvadim.datavalidation.validation.validator;

import io.github.flagvadim.datavalidation.validation.annotation.ValidPublicationYear;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Year;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Publication Year Validator Tests")
class PublicationYearValidatorTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    @DisplayName("Should accept current year")
    void testCurrentYear() {
        int currentYear = Year.now().getValue();
        TestDto dto = new TestDto(currentYear);
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept past year")
    void testPastYear() {
        TestDto dto = new TestDto(1900);
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept minimum valid year")
    void testMinValidYear() {
        TestDto dto = new TestDto(1000);
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject year below minimum")
    void testYearBelowMin() {
        TestDto dto = new TestDto(999);
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject null year when required")
    void testNullYearWhenRequired() {
        TestDto dto = new TestDto(null);
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept null year when not required")
    void testNullYearWhenNotRequired() {
        TestDtoOptional dto = new TestDtoOptional(null);
        Set<ConstraintViolation<TestDtoOptional>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    // Test DTOs
    record TestDto(@ValidPublicationYear(required = true) Integer year) {
    }

    record TestDtoOptional(@ValidPublicationYear(required = false) Integer year) {
    }
}