package io.github.flagvadim.datavalidation.validation.annotation;

import io.github.flagvadim.datavalidation.validation.ValidationMessages;
import io.github.flagvadim.datavalidation.validation.validator.ISBNValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Validates ISBN format and checksum.
 */
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ISBNValidator.class)
@Repeatable(ValidISBN.List.class)
@Documented
public @interface ValidISBN {
    
    String message() default ValidationMessages.ISBN.INVALID;
    
    Class<?>[] groups() default {};
    
    Class<? extends Payload>[] payload() default {};
    
    boolean required() default true;
    
    @Target({ElementType.FIELD, ElementType.PARAMETER})
    @Retention(RetentionPolicy.RUNTIME)
    @Documented
    @interface List {
        ValidISBN[] value();
    }
}