package io.github.flagvadim.datavalidation.validation.checker;

/**
 * Interface for uniqueness validation checkers.
 *
 * <p>This interface defines the contract for validating uniqueness of entity fields,
 * supporting both CREATE and UPDATE operations.</p>
 *
 * @param <T> the type of value being checked for uniqueness
 */
public interface UniquenessChecker<T> {

    /**
     * Validates that a value is unique for a CREATE operation.
     *
     * @param value the value to check for uniqueness
     * @throws io.github.flagvadim.datavalidation.exception.duplicate.DuplicateException if the value already exists
     */
    void validateForCreate(T value);

    /**
     * Validates that a value is unique for an UPDATE operation.
     *
     * <p>This method handles the special case where an entity can keep its current value.</p>
     *
     * @param value        the new value from the update request
     * @param currentValue the current value of the entity being updated
     * @param entityId     the ID of the entity being updated
     * @throws io.github.flagvadim.datavalidation.exception.duplicate.DuplicateException if the new value already exists for another entity
     */
    void validateForUpdate(T value, T currentValue, Long entityId);
}