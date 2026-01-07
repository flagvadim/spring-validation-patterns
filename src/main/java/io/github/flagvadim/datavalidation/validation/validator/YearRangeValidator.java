package io.github.flagvadim.datavalidation.validation.validator;

import io.github.flagvadim.datavalidation.dto.BookSearchQuery;
import io.github.flagvadim.datavalidation.validation.annotation.ValidYearRange;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Cross-field validator ensuring start year does not exceed end year.
 */
public class YearRangeValidator implements ConstraintValidator<ValidYearRange, BookSearchQuery> {
    
    @Override
    public boolean isValid(BookSearchQuery query, ConstraintValidatorContext context) {
        if (query == null) {
            return true;
        }
        
        Integer startYear = query.startYear();
        Integer endYear = query.endYear();
        
        if (startYear == null || endYear == null) {
            return true;
        }
        
        return startYear <= endYear;
    }
}