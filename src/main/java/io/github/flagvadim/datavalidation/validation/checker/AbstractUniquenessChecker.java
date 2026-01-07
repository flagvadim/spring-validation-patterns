package io.github.flagvadim.datavalidation.validation.checker;

import io.github.flagvadim.datavalidation.exception.duplicate.DuplicateException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;

/**
 * Template pattern implementation for uniqueness validation.
 * Subclasses provide entity-specific repository queries and exception construction.
 *
 * @param <T> type of value being validated for uniqueness
 */
@RequiredArgsConstructor
public abstract class AbstractUniquenessChecker<T> implements UniquenessChecker<T> {
    
    protected final MessageSource messageSource;
    
    @Override
    public void validateForCreate(T value) {
        if (exists(value)) {
            throw createDuplicateException(value);
        }
    }
    
    @Override
    public void validateForUpdate(T value, T currentValue, Long entityId) {
        if (value == null || value.equals(currentValue)) {
            return;
        }
        
        if (existsForOtherEntity(value, entityId)) {
            throw createDuplicateException(value);
        }
    }
    
    /**
     * Check if value exists in database.
     */
    protected abstract boolean exists(T value);
    
    /**
     * Check if value exists for a different entity.
     */
    protected abstract boolean existsForOtherEntity(T value, Long entityId);
    
    /**
     * Create appropriate exception for this uniqueness violation.
     */
    protected abstract DuplicateException createDuplicateException(T value);
}