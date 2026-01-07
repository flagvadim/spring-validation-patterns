package io.github.flagvadim.datavalidation.validation.validator;

import io.github.flagvadim.datavalidation.validation.annotation.ValidPersonName;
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

@DisplayName("Person Name Validator Tests")
class PersonNameValidatorTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    @DisplayName("Should accept valid simple name")
    void testValidSimpleName() {
        TestDto dto = new TestDto("John");
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept valid name with hyphen")
    void testValidNameWithHyphen() {
        TestDto dto = new TestDto("Mary-Jane");
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept valid name with apostrophe")
    void testValidNameWithApostrophe() {
        TestDto dto = new TestDto("O'Connor");
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept valid name with spaces")
    void testValidNameWithSpaces() {
        TestDto dto = new TestDto("Jean Pierre");
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept valid name with accented characters")
    void testValidNameWithAccents() {
        TestDto dto = new TestDto("François");
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject name that is too short")
    void testNameTooShort() {
        TestDto dto = new TestDto("A");
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject name that is too long")
    void testNameTooLong() {
        String longName = "a".repeat(51);
        TestDto dto = new TestDto(longName);
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept name at minimum length boundary")
    void testNameAtMinLength() {
        TestDto dto = new TestDto("Jo");
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept name at maximum length boundary")
    void testNameAtMaxLength() {
        String maxName = "a".repeat(50);
        TestDto dto = new TestDto(maxName);
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject name containing numbers")
    void testNameWithNumbers() {
        TestDto dto = new TestDto("John123");
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject name with invalid special characters")
    void testNameWithSpecialChars() {
        TestDto dto = new TestDto("John@Smith");
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject null name when required")
    void testNullNameWhenRequired() {
        TestDto dto = new TestDto(null);
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept null name when not required")
    void testNullNameWhenNotRequired() {
        TestDtoOptional dto = new TestDtoOptional(null);
        Set<ConstraintViolation<TestDtoOptional>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject blank name when required")
    void testBlankNameWhenRequired() {
        TestDto dto = new TestDto("   ");
        Set<ConstraintViolation<TestDto>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept blank name when not required")
    void testBlankNameWhenNotRequired() {
        TestDtoOptional dto = new TestDtoOptional("   ");
        Set<ConstraintViolation<TestDtoOptional>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    // Test DTOs
    record TestDto(@ValidPersonName(required = true) String name) {
    }

    record TestDtoOptional(@ValidPersonName(required = false) String name) {
    }
}