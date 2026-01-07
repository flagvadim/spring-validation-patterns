package io.github.flagvadim.datavalidation.exception.duplicate;

import io.github.flagvadim.datavalidation.validation.ValidationMessages;
import org.springframework.context.MessageSource;

/**
 * Exception thrown when attempting to create or update an author with an email
 * that already exists in the database.
 */
public class DuplicateEmailException extends DuplicateException {

    public DuplicateEmailException(MessageSource messageSource) {
        super(resolveMessage(messageSource, ValidationMessages.Email.DUPLICATE));
    }
}