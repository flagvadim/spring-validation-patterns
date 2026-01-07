package io.github.flagvadim.datavalidation.exception.notfound;

import io.github.flagvadim.datavalidation.exception.LocalizedException;

/**
 * Base class for resource not found scenarios.
 *
 * <p>Enables centralized HTTP 404 handling via polymorphic exception catching.</p>
 */
public abstract class ResourceNotFoundException extends LocalizedException {
    
    protected ResourceNotFoundException(String message) {
        super(message);
    }
}