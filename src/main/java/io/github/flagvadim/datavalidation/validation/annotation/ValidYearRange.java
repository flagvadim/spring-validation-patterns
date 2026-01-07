package io.github.flagvadim.datavalidation.validation.annotation;

import io.github.flagvadim.datavalidation.validation.ValidationMessages;
import io.github.flagvadim.datavalidation.validation.validator.YearRangeValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Cross-field validation ensuring start year does not exceed end year.
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = YearRangeValidator.class)
@Documented
public @interface ValidYearRange {
    
    String message() default ValidationMessages.Year.RANGE_INVALID;
    
    Class<?>[] groups() default {};
    
    Class<? extends Payload>[] payload() default {};
}