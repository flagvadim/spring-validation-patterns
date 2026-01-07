package io.github.flagvadim.datavalidation.exception.notfound;

import io.github.flagvadim.datavalidation.validation.ValidationMessages;
import org.springframework.context.MessageSource;

/**
 * Exception thrown when an Author entity is not found.
 * Internally resolves its own message using ValidationMessages.AUTHOR_NOT_FOUND.
 */
public class AuthorNotFoundException extends ResourceNotFoundException {
    public AuthorNotFoundException(MessageSource messageSource) {
        super(resolveMessage(messageSource, ValidationMessages.Resource.AUTHOR_NOT_FOUND));
    }
}