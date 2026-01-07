package io.github.flagvadim.datavalidation.exception.duplicate;

import io.github.flagvadim.datavalidation.validation.ValidationMessages;
import org.springframework.context.MessageSource;

/**
 * Exception thrown when attempting to create or update a book with an ISBN
 * that already exists in the database.
 */
public class DuplicateIsbnException extends DuplicateException {

    public DuplicateIsbnException(MessageSource messageSource) {
        super(resolveMessage(messageSource, ValidationMessages.ISBN.DUPLICATE));
    }
}