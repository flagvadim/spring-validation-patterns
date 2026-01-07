package io.github.flagvadim.datavalidation.validation;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Central repository for field length and validation constraints.
 * These constants ensure consistency between entity definitions,
 * validation annotations, and validators.
 *
 * <p>All field length constraints are defined here to maintain a single source of truth.
 * This prevents inconsistencies between database column definitions and validation rules.</p>
 *
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ValidationConstraints {

    public static final int PERSON_NAME_MIN_LENGTH = 2;
    public static final int PERSON_NAME_MAX_LENGTH = 50;
    public static final int EMAIL_MAX_LENGTH = 100;
    public static final int BIOGRAPHY_MAX_LENGTH = 1000;
    public static final int BOOK_TITLE_MAX_LENGTH = 200;
    public static final int BOOK_ISBN_MAX_LENGTH = 20;
    public static final int BOOK_DESCRIPTION_MAX_LENGTH = 2000;
    public static final int BOOK_SEARCH_TITLE_MAX_LENGTH = 100;
}