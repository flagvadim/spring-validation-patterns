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

@DisplayName("Book Search Validator Tests")
class BookSearchValidatorTest {
    
    private Validator validator;
    
    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }
    
    @Test
    @DisplayName("Should accept search by title only")
    void testSearchByTitle() {
        BookSearchQuery query = new BookSearchQuery("Java", null, null);
        Set<ConstraintViolation<BookSearchQuery>> violations = validator.validate(query);
        assertTrue(violations.isEmpty());
    }
    
    @Test
    @DisplayName("Should accept search by start year only")
    void testSearchByStartYear() {
        BookSearchQuery query = new BookSearchQuery(null, 2020, null);
        Set<ConstraintViolation<BookSearchQuery>> violations = validator.validate(query);
        assertTrue(violations.isEmpty());
    }
    
    @Test
    @DisplayName("Should accept search by end year only")
    void testSearchByEndYear() {
        BookSearchQuery query = new BookSearchQuery(null, null, 2023);
        Set<ConstraintViolation<BookSearchQuery>> violations = validator.validate(query);
        assertTrue(violations.isEmpty());
    }
    
    @Test
    @DisplayName("Should accept search by year range")
    void testSearchByYearRange() {
        BookSearchQuery query = new BookSearchQuery(null, 2000, 2010);
        Set<ConstraintViolation<BookSearchQuery>> violations = validator.validate(query);
        assertTrue(violations.isEmpty());
    }
    
    @Test
    @DisplayName("Should accept search with multiple parameters")
    void testSearchMultipleParams() {
        BookSearchQuery query = new BookSearchQuery("Java", 2020, 2023);
        Set<ConstraintViolation<BookSearchQuery>> violations = validator.validate(query);
        assertTrue(violations.isEmpty());
    }
    
    @Test
    @DisplayName("Should reject search with no parameters")
    void testSearchNoParams() {
        BookSearchQuery query = new BookSearchQuery(null, null, null);
        Set<ConstraintViolation<BookSearchQuery>> violations = validator.validate(query);
        assertFalse(violations.isEmpty(), "Search with no parameters should be invalid");
    }
}