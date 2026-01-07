package io.github.flagvadim.datavalidation.dto;

public record BookResponse(
        Long id,
        String isbn,
        String description,
        Integer publicationYear,
        String title,
        AuthorSummaryResponse author
) {
}