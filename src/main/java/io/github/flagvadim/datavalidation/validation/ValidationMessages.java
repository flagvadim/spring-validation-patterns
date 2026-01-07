package io.github.flagvadim.datavalidation.validation;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ValidationMessages {

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static final class Book {
        public static final String TITLE_REQUIRED = "{validation.book.title.required}";

        public static final String TITLE_SIZE = "{validation.book.title.size}";

        public static final String DESCRIPTION_SIZE = "{validation.book.description.size}";

        public static final String SEARCH_REQUIRED = "{validation.book.search.required}";
    }

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static final class ISBN {
        public static final String INVALID = "{validation.isbn.invalid}";

        public static final String DUPLICATE = "{validation.isbn.duplicate}";
    }

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static final class Email {
        public static final String REQUIRED = "{validation.email.required}";

        public static final String DUPLICATE = "{validation.email.duplicate}";
    }

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static final class PersonName {
        public static final String REQUIRED = "{validation.person.name.required}";
    }

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static final class Year {
        public static final String REQUIRED = "{validation.year.required}";

        public static final String RANGE_INVALID = "{validation.year.range.invalid}";
    }

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static final class EntityId {
        public static final String REQUIRED = "{validation.id.required}";

        public static final String POSITIVE = "{validation.id.positive}";
    }

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static final class Biography {
        public static final String SIZE = "{validation.biography.size}";
    }

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static final class Resource {
        public static final String AUTHOR_NOT_FOUND = "{validation.resource.author.notfound}";

        public static final String BOOK_NOT_FOUND = "{validation.resource.book.notfound}";
    }

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static final class Error {
        public static final String DATA_INTEGRITY = "{error.data.integrity}";

        public static final String DATA_INTEGRITY_UNIQUE = "{error.data.integrity.unique}";

        public static final String INVALID_JSON = "{error.invalid.json}";

        public static final String UNEXPECTED = "{error.unexpected}";

        public static final String VALIDATION_FAILED = "{error.validation.failed}";
    }
}