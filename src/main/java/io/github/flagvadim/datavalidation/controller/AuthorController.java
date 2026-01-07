package io.github.flagvadim.datavalidation.controller;

import io.github.flagvadim.datavalidation.dto.AuthorRequest;
import io.github.flagvadim.datavalidation.dto.AuthorResponse;
import io.github.flagvadim.datavalidation.service.AuthorService;
import io.github.flagvadim.datavalidation.validation.annotation.ValidEntityId;
import io.github.flagvadim.datavalidation.validation.group.OnCreate;
import io.github.flagvadim.datavalidation.validation.group.OnUpdate;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/authors")
@Validated
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponse> getAuthorById(
            @PathVariable @ValidEntityId Long id) {
        AuthorResponse author = authorService.getAuthorById(id);
        return ResponseEntity.ok(author);
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> createAuthor(
            @Validated(OnCreate.class) @RequestBody AuthorRequest request) {
        AuthorResponse author = authorService.createAuthor(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(author);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorResponse> updateAuthor(
            @PathVariable @ValidEntityId Long id,
            @Validated(OnUpdate.class) @RequestBody AuthorRequest request) {
        AuthorResponse author = authorService.updateAuthor(id, request);
        return ResponseEntity.ok(author);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthor(
            @PathVariable @ValidEntityId Long id) {
        authorService.deleteAuthor(id);
        return ResponseEntity.noContent().build();
    }
}