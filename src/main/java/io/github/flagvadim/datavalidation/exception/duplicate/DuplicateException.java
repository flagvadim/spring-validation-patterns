package io.github.flagvadim.datavalidation.exception.duplicate;

import io.github.flagvadim.datavalidation.exception.LocalizedException;

/**
 * Base class for duplicate resource violations.
 *
 * <p>Enables polymorphic exception handling: a single GlobalExceptionHandler method
 * can catch all duplicate scenarios and return HTTP 409 CONFLICT consistently.</p>
 */
public abstract class DuplicateException extends LocalizedException {
    
    protected DuplicateException(String message) {
        super(message);
    }
}