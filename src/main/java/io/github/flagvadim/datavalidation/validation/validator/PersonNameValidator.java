package io.github.flagvadim.datavalidation.validation.validator;

import io.github.flagvadim.datavalidation.validation.ValidationPatterns;
import io.github.flagvadim.datavalidation.validation.annotation.ValidPersonName;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Validates person name format using regex patterns.
 */
public class PersonNameValidator implements ConstraintValidator<ValidPersonName, String> {
    
    private int min;
    private int max;
    private boolean required;
    
    @Override
    public void initialize(ValidPersonName annotation) {
        this.min = annotation.min();
        this.max = annotation.max();
        this.required = annotation.required();
    }
    
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.trim().isEmpty()) {
            return !required;
        }
        
        String trimmedValue = value.trim();
        
        if (trimmedValue.length() < min || trimmedValue.length() > max) {
            return false;
        }
        
        return trimmedValue.matches(ValidationPatterns.PERSON_NAME);
    }
}