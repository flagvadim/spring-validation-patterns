package io.github.flagvadim.datavalidation.validation.annotation;

import io.github.flagvadim.datavalidation.validation.ValidationMessages;
import io.github.flagvadim.datavalidation.validation.validator.PersonNameValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static io.github.flagvadim.datavalidation.validation.ValidationConstraints.*;

/**
 * Validates person name format and length.
 */
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PersonNameValidator.class)
@Repeatable(ValidPersonName.List.class)
@Documented
public @interface ValidPersonName {
    
    String message() default ValidationMessages.PersonName.REQUIRED;
    
    Class<?>[] groups() default {};
    
    Class<? extends Payload>[] payload() default {};
    
    int min() default PERSON_NAME_MIN_LENGTH;
    
    int max() default PERSON_NAME_MAX_LENGTH;
    
    boolean required() default true;
    
    @Target({ElementType.FIELD, ElementType.PARAMETER})
    @Retention(RetentionPolicy.RUNTIME)
    @Documented
    @interface List {
        ValidPersonName[] value();
    }
}