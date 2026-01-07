package io.github.flagvadim.datavalidation.dto;

import io.github.flagvadim.datavalidation.validation.annotation.ValidEntityId;
import io.github.flagvadim.datavalidation.validation.annotation.ValidISBN;
import io.github.flagvadim.datavalidation.validation.annotation.ValidPublicationYear;
import io.github.flagvadim.datavalidation.validation.group.OnCreate;
import io.github.flagvadim.datavalidation.validation.group.OnUpdate;
import io.github.flagvadim.datavalidation.validation.ValidationMessages;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import static io.github.flagvadim.datavalidation.validation.ValidationConstraints.*;

public record BookRequest(
        @ValidISBN(groups = OnCreate.class)
        @ValidISBN(required = false, groups = OnUpdate.class)
        String isbn,

        @Size(max = BOOK_DESCRIPTION_MAX_LENGTH, message = ValidationMessages.Book.DESCRIPTION_SIZE)
        String description,

        @ValidPublicationYear(groups = OnCreate.class)
        @ValidPublicationYear(required = false, groups = OnUpdate.class)
        Integer publicationYear,

        @NotBlank(message = ValidationMessages.Book.TITLE_REQUIRED, groups = OnCreate.class)
        @Size(max = BOOK_TITLE_MAX_LENGTH, message = ValidationMessages.Book.TITLE_SIZE)
        String title,

        @ValidEntityId(groups = OnCreate.class)
        Long authorId
) {
}