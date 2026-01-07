package io.github.flagvadim.datavalidation.service;

import io.github.flagvadim.datavalidation.dto.BookRequest;
import io.github.flagvadim.datavalidation.dto.BookResponse;
import io.github.flagvadim.datavalidation.dto.BookSearchQuery;
import io.github.flagvadim.datavalidation.entity.Author;
import io.github.flagvadim.datavalidation.entity.Book;
import io.github.flagvadim.datavalidation.exception.notfound.AuthorNotFoundException;
import io.github.flagvadim.datavalidation.exception.notfound.BookNotFoundException;
import io.github.flagvadim.datavalidation.mapper.BookMapper;
import io.github.flagvadim.datavalidation.repository.AuthorRepository;
import io.github.flagvadim.datavalidation.repository.BookRepository;
import io.github.flagvadim.datavalidation.validation.annotation.ValidEntityId;
import io.github.flagvadim.datavalidation.validation.checker.IsbnUniquenessChecker;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Optional;

@Service
@Validated
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookMapper bookMapper;
    private final MessageSource messageSource;
    private final IsbnUniquenessChecker isbnUniquenessChecker;

    public BookResponse getBookById(@ValidEntityId Long id) {
        Book book = getBookOrThrow(bookRepository.findById(id));
        return bookMapper.toDTO(book);
    }

    public BookResponse createBook(@Valid BookRequest request) {
        isbnUniquenessChecker.validateForCreate(request.isbn());

        Author author = getAuthorOrThrow(authorRepository.findById(request.authorId()));

        Book book = bookMapper.toEntity(request);
        book.setAuthor(author);

        Book savedBook = bookRepository.save(book);
        return bookMapper.toDTO(savedBook);
    }

    public BookResponse updateBook(@ValidEntityId Long id, @Valid BookRequest request) {
        Book book = getBookOrThrow(bookRepository.findById(id));

        isbnUniquenessChecker.validateForUpdate(request.isbn(), book.getIsbn(), id);

        bookMapper.updateEntityFromRequest(request, book);

        if (request.authorId() != null) {
            Author author = getAuthorOrThrow(authorRepository.findById(request.authorId()));
            book.setAuthor(author);
        }

        Book updatedBook = bookRepository.save(book);
        return bookMapper.toDTO(updatedBook);
    }

    public void deleteBook(@ValidEntityId Long id) {
        ensureBookExists(id);
        bookRepository.deleteById(id);
    }

    public List<BookResponse> searchBooks(@Valid BookSearchQuery query) {
        List<Book> books = bookRepository.searchBooks(query.title(), query.startYear(), query.endYear());
        return bookMapper.toDTOList(books);
    }

    private Author getAuthorOrThrow(Optional<Author> authorOptional) {
        return authorOptional.orElseThrow(() -> new AuthorNotFoundException(messageSource));
    }

    private Book getBookOrThrow(Optional<Book> bookOptional) {
        return bookOptional.orElseThrow(() -> new BookNotFoundException(messageSource));
    }

    private void ensureBookExists(Long bookId) {
        if (!bookRepository.existsById(bookId)) {
            throw new BookNotFoundException(messageSource);
        }
    }
}