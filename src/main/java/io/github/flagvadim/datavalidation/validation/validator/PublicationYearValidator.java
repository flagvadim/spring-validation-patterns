package io.github.flagvadim.datavalidation.validation.validator;

import io.github.flagvadim.datavalidation.validation.annotation.ValidPublicationYear;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Validates year values within configurable bounds.
 */
public class PublicationYearValidator implements ConstraintValidator<ValidPublicationYear, Integer> {
    
    private boolean required;
    private int min;
    private int max;
    
    @Override
    public void initialize(ValidPublicationYear annotation) {
        this.required = annotation.required();
        this.min = annotation.min();
        this.max = annotation.max();
    }
    
    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        if (value == null) {
            return !required;
        }
        
        return value >= min && value <= max;
    }
}