package io.github.flagvadim.datavalidation.exception.notfound;

import io.github.flagvadim.datavalidation.validation.ValidationMessages;
import org.springframework.context.MessageSource;

/**
 * Exception thrown when a Book entity is not found.
 * Internally resolves its own message using ValidationMessages.BOOK_NOT_FOUND.
 */
public class BookNotFoundException extends ResourceNotFoundException {
    public BookNotFoundException(MessageSource messageSource) {
        super(resolveMessage(messageSource, ValidationMessages.Resource.BOOK_NOT_FOUND));
    }
}