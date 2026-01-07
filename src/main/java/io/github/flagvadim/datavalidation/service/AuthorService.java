package io.github.flagvadim.datavalidation.service;

import io.github.flagvadim.datavalidation.dto.AuthorRequest;
import io.github.flagvadim.datavalidation.dto.AuthorResponse;
import io.github.flagvadim.datavalidation.entity.Author;
import io.github.flagvadim.datavalidation.exception.notfound.AuthorNotFoundException;
import io.github.flagvadim.datavalidation.mapper.AuthorMapper;
import io.github.flagvadim.datavalidation.repository.AuthorRepository;
import io.github.flagvadim.datavalidation.validation.checker.EmailUniquenessChecker;
import io.github.flagvadim.datavalidation.validation.annotation.ValidEntityId;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Optional;

@Service
@Validated
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;
    private final MessageSource messageSource;
    private final EmailUniquenessChecker emailUniquenessChecker;

    public AuthorResponse getAuthorById(@ValidEntityId Long id) {
        Author author = getAuthorOrThrow(authorRepository.findById(id));
        return authorMapper.toDTO(author);
    }

    public AuthorResponse createAuthor(@Valid AuthorRequest request) {
        emailUniquenessChecker.validateForCreate(request.email());

        Author author = authorMapper.toEntity(request);
        Author savedAuthor = authorRepository.save(author);
        return authorMapper.toDTO(savedAuthor);
    }

    public AuthorResponse updateAuthor(@ValidEntityId Long id, @Valid AuthorRequest request) {
        Author author = getAuthorOrThrow(authorRepository.findById(id));

        emailUniquenessChecker.validateForUpdate(request.email(), author.getEmail(), id);

        authorMapper.updateEntityFromRequest(request, author);
        Author updatedAuthor = authorRepository.save(author);
        return authorMapper.toDTO(updatedAuthor);
    }

    public void deleteAuthor(@ValidEntityId Long id) {
        ensureAuthorExists(id);
        authorRepository.deleteById(id);
    }

    private void ensureAuthorExists(Long authorId) {
        if (!authorRepository.existsById(authorId)) {
            throw new AuthorNotFoundException(messageSource);
        }
    }

    private Author getAuthorOrThrow(Optional<Author> authorOptional) {
        return authorOptional.orElseThrow(() -> new AuthorNotFoundException(messageSource));
    }

}