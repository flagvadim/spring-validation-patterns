package io.github.flagvadim.datavalidation.dto;

public record AuthorResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String biography,
        Integer bookCount
) {
}