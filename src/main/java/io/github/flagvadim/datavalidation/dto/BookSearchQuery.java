package io.github.flagvadim.datavalidation.dto;

import io.github.flagvadim.datavalidation.validation.ValidationConstraints;
import io.github.flagvadim.datavalidation.validation.annotation.ValidPublicationYear;
import io.github.flagvadim.datavalidation.validation.annotation.ValidBookSearch;
import io.github.flagvadim.datavalidation.validation.annotation.ValidYearRange;
import jakarta.validation.constraints.Size;

@ValidBookSearch
@ValidYearRange
public record BookSearchQuery(
        @Size(max = ValidationConstraints.BOOK_SEARCH_TITLE_MAX_LENGTH)
        String title,

        @ValidPublicationYear(required = false)
        Integer startYear,

        @ValidPublicationYear(required = false)
        Integer endYear
) {
}