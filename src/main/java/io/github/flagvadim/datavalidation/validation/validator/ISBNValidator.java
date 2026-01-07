package io.github.flagvadim.datavalidation.validation.validator;

import io.github.flagvadim.datavalidation.validation.annotation.ValidISBN;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Validates ISBNs using Apache Commons Validator to verify checksums for both ISBN-10 and ISBN-13 formats.
 */
public class ISBNValidator implements ConstraintValidator<ValidISBN, String> {
    
    private static final org.apache.commons.validator.routines.ISBNValidator APACHE_ISBN_VALIDATOR =
            org.apache.commons.validator.routines.ISBNValidator.getInstance();
    
    private boolean required;
    
    @Override
    public void initialize(ValidISBN annotation) {
        this.required = annotation.required();
    }
    
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.trim().isEmpty()) {
            return !required;
        }
        
        String cleanedIsbn = value.trim()
            .replaceAll("(?i)^ISBN\\s*", "")
            .replaceAll("-", "");
        
        return APACHE_ISBN_VALIDATOR.isValid(cleanedIsbn);
    }
}