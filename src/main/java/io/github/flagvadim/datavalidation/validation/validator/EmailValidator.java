package io.github.flagvadim.datavalidation.validation.validator;

import io.github.flagvadim.datavalidation.validation.annotation.ValidEmail;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import static io.github.flagvadim.datavalidation.validation.ValidationConstraints.*;

/**
 * Validates email addresses using Apache Commons EmailValidator for RFC compliance.
 */
public class EmailValidator implements ConstraintValidator<ValidEmail, String> {
    
    private static final org.apache.commons.validator.routines.EmailValidator EMAIL_VALIDATOR =
        org.apache.commons.validator.routines.EmailValidator.getInstance();
    
    private boolean required;
    
    @Override
    public void initialize(ValidEmail annotation) {
        this.required = annotation.required();
    }
    
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return !required;
        }
        
        String trimmed = value.trim();
        
        if (trimmed.length() > EMAIL_MAX_LENGTH) {
            return false;
        }
        
        return EMAIL_VALIDATOR.isValid(trimmed);
    }
}