package io.github.flagvadim.datavalidation.dto;

public record AuthorSummaryResponse(
        Long id,
        String fullName,
        String email
) {
}