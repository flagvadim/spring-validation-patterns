package io.github.flagvadim.datavalidation.validation.annotation;

import io.github.flagvadim.datavalidation.validation.ValidationMessages;
import io.github.flagvadim.datavalidation.validation.validator.PublicationYearValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Validates publication year within configured range.
 */
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PublicationYearValidator.class)
@Repeatable(ValidPublicationYear.List.class)
@Documented
public @interface ValidPublicationYear {
    
    String message() default ValidationMessages.Year.REQUIRED;
    
    Class<?>[] groups() default {};
    
    Class<? extends Payload>[] payload() default {};
    
    boolean required() default true;
    
    int min() default 1000;
    
    int max() default 9999;
    
    @Target({ElementType.FIELD, ElementType.PARAMETER})
    @Retention(RetentionPolicy.RUNTIME)
    @Documented
    @interface List {
        ValidPublicationYear[] value();
    }
}