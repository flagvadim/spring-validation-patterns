package io.github.flagvadim.datavalidation.validation.annotation;

import io.github.flagvadim.datavalidation.validation.ValidationMessages;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Validates entity identifiers as non-null positive values.
 */
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {})
@NotNull(message = ValidationMessages.EntityId.REQUIRED)
@Positive(message = ValidationMessages.EntityId.POSITIVE)
@Documented
public @interface ValidEntityId {
    
    String message() default ValidationMessages.EntityId.REQUIRED;
    
    Class<?>[] groups() default {};
    
    Class<? extends Payload>[] payload() default {};
}