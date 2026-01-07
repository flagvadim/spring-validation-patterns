package io.github.flagvadim.datavalidation.controller;

import io.github.flagvadim.datavalidation.dto.BookRequest;
import io.github.flagvadim.datavalidation.dto.BookResponse;
import io.github.flagvadim.datavalidation.dto.BookSearchQuery;
import io.github.flagvadim.datavalidation.service.BookService;
import io.github.flagvadim.datavalidation.validation.annotation.ValidEntityId;
import io.github.flagvadim.datavalidation.validation.group.OnCreate;
import io.github.flagvadim.datavalidation.validation.group.OnUpdate;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@Validated
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping
    public ResponseEntity<List<BookResponse>> getBooks(@Valid BookSearchQuery query) {
        List<BookResponse> books = bookService.searchBooks(query);
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getBookById(
            @PathVariable @ValidEntityId Long id) {
        BookResponse book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }

    @PostMapping
    public ResponseEntity<BookResponse> createBook(
            @Validated(OnCreate.class) @RequestBody BookRequest request) {
        BookResponse book = bookService.createBook(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> updateBook(
            @PathVariable @ValidEntityId Long id,
            @Validated(OnUpdate.class) @RequestBody BookRequest request) {
        BookResponse book = bookService.updateBook(id, request);
        return ResponseEntity.ok(book);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(
            @PathVariable @ValidEntityId Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}