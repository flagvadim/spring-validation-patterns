package io.github.flagvadim.datavalidation.validation.annotation;

import io.github.flagvadim.datavalidation.validation.ValidationMessages;
import io.github.flagvadim.datavalidation.validation.validator.BookSearchValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Validates that at least one search parameter is provided.
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = BookSearchValidator.class)
@Documented
public @interface ValidBookSearch {
    
    String message() default ValidationMessages.Book.SEARCH_REQUIRED;
    
    Class<?>[] groups() default {};
    
    Class<? extends Payload>[] payload() default {};
}