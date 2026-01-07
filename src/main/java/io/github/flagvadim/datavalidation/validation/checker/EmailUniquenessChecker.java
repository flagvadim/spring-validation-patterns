package io.github.flagvadim.datavalidation.validation.checker;

import io.github.flagvadim.datavalidation.exception.duplicate.DuplicateEmailException;
import io.github.flagvadim.datavalidation.exception.duplicate.DuplicateException;
import io.github.flagvadim.datavalidation.repository.AuthorRepository;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

/**
 * Service-layer uniqueness validation for email addresses.
 * Prevents duplicate emails before database operations, handling both create and update scenarios.
 */
@Component
public class EmailUniquenessChecker extends AbstractUniquenessChecker<String> {

    private final AuthorRepository repository;

    public EmailUniquenessChecker(MessageSource messageSource, AuthorRepository repository) {
        super(messageSource);
        this.repository = repository;
    }

    @Override
    protected boolean exists(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    protected boolean existsForOtherEntity(String email, Long authorId) {
        return repository.existsByEmailAndIdNot(email, authorId);
    }

    @Override
    protected DuplicateException createDuplicateException(String email) {
        return new DuplicateEmailException(messageSource);
    }
}