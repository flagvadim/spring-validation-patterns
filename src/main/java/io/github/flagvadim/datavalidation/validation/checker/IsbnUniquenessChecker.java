package io.github.flagvadim.datavalidation.validation.checker;

import io.github.flagvadim.datavalidation.exception.duplicate.DuplicateException;
import io.github.flagvadim.datavalidation.exception.duplicate.DuplicateIsbnException;
import io.github.flagvadim.datavalidation.repository.BookRepository;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

/**
 * Service-layer uniqueness validation for ISBN values.
 * Prevents duplicate ISBNs before database operations, handling both create and update scenarios.
 */
@Component
public class IsbnUniquenessChecker extends AbstractUniquenessChecker<String> {

    private final BookRepository repository;

    public IsbnUniquenessChecker(MessageSource messageSource, BookRepository repository) {
        super(messageSource);
        this.repository = repository;
    }

    @Override
    protected boolean exists(String isbn) {
        return repository.existsByIsbn(isbn);
    }

    @Override
    protected boolean existsForOtherEntity(String isbn, Long bookId) {
        return repository.existsByIsbnAndIdNot(isbn, bookId);
    }

    @Override
    protected DuplicateException createDuplicateException(String isbn) {
        return new DuplicateIsbnException(messageSource);
    }
}