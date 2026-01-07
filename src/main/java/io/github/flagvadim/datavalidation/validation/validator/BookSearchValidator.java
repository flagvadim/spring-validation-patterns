package io.github.flagvadim.datavalidation.validation.validator;

import io.github.flagvadim.datavalidation.dto.BookSearchQuery;
import io.github.flagvadim.datavalidation.validation.annotation.ValidBookSearch;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Ensures at least one search parameter is specified to prevent unrestricted queries.
 */
public class BookSearchValidator implements ConstraintValidator<ValidBookSearch, BookSearchQuery> {
    
    @Override
    public boolean isValid(BookSearchQuery query, ConstraintValidatorContext context) {
        if (query == null) {
            return false;
        }
        
        boolean hasTitle = query.title() != null && !query.title().isBlank();
        boolean hasYearRange = query.startYear() != null || query.endYear() != null;
        
        return hasTitle || hasYearRange;
    }
}