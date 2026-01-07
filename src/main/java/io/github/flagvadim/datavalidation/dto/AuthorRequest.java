package io.github.flagvadim.datavalidation.dto;

import io.github.flagvadim.datavalidation.validation.annotation.ValidPersonName;
import io.github.flagvadim.datavalidation.validation.annotation.ValidEmail;
import io.github.flagvadim.datavalidation.validation.group.OnCreate;
import io.github.flagvadim.datavalidation.validation.group.OnUpdate;
import io.github.flagvadim.datavalidation.validation.ValidationMessages;
import jakarta.validation.constraints.Size;

import static io.github.flagvadim.datavalidation.validation.ValidationConstraints.*;

public record AuthorRequest(
        @ValidPersonName(groups = OnCreate.class)
        @ValidPersonName(required = false, groups = OnUpdate.class)
        String firstName,

        @ValidPersonName(groups = OnCreate.class)
        @ValidPersonName(required = false, groups = OnUpdate.class)
        String lastName,

        @ValidEmail(groups = OnCreate.class)
        @ValidEmail(required = false, groups = OnUpdate.class)
        String email,

        @Size(max = BIOGRAPHY_MAX_LENGTH, message = ValidationMessages.Biography.SIZE)
        String biography
) {
}