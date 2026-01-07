package io.github.flagvadim.datavalidation.validation.validator;

import io.github.flagvadim.datavalidation.dto.BookSearchQuery;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Year Range Validator Tests")
class YearRangeValidatorTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    @DisplayName("Should accept valid year range")
    void testValidRange() {
        BookSearchQuery query = new BookSearchQuery(null, 2000, 2010);
        Set<ConstraintViolation<BookSearchQuery>> violations = validator.validate(query);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept same year for start and end")
    void testSameYear() {
        BookSearchQuery query = new BookSearchQuery(null, 2000, 2000);
        Set<ConstraintViolation<BookSearchQuery>> violations = validator.validate(query);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject invalid range where start > end")
    void testInvalidRange() {
        BookSearchQuery query = new BookSearchQuery(null, 2010, 2000);
        Set<ConstraintViolation<BookSearchQuery>> violations = validator.validate(query);
        assertFalse(violations.isEmpty());
        assertEquals(1, violations.size());
    }

    @Test
    @DisplayName("Should accept null startYear with valid endYear")
    void testNullStartYear() {
        BookSearchQuery query = new BookSearchQuery(null, null, 2010);
        Set<ConstraintViolation<BookSearchQuery>> violations = validator.validate(query);
        assertTrue(violations.isEmpty(), "Should accept null startYear with valid endYear");
    }

    @Test
    @DisplayName("Should accept valid startYear with null endYear")
    void testNullEndYear() {
        BookSearchQuery query = new BookSearchQuery(null, 2000, null);
        Set<ConstraintViolation<BookSearchQuery>> violations = validator.validate(query);
        assertTrue(violations.isEmpty(), "Should accept valid startYear with null endYear");
    }

    @Test
    @DisplayName("Should accept both years as null when title is provided")
    void testBothYearsNull() {
        BookSearchQuery query = new BookSearchQuery("Java", null, null);
        Set<ConstraintViolation<BookSearchQuery>> violations = validator.validate(query);
        assertTrue(violations.isEmpty(), "Should accept both years as null when title is provided");
    }
}