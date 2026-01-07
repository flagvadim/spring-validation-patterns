package io.github.flagvadim.datavalidation.exception;

import io.github.flagvadim.datavalidation.util.MessageResolver;
import org.springframework.context.MessageSource;

/**
 * Base exception class with localized message resolution support.
 *
 * <p>This abstract class provides common message resolution functionality
 * to reduce code duplication across exception classes.</p>
 */
public abstract class LocalizedException extends RuntimeException {
    
    protected LocalizedException(String message) {
        super(message);
    }
    
    /**
     * Resolves localized message from message source.
     */
    protected static String resolveMessage(MessageSource messageSource, String key, Object... args) {
        return MessageResolver.resolve(messageSource, key, args);
    }
}