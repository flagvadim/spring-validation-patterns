package io.github.flagvadim.datavalidation.validation;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Central repository for validation regex patterns used across the application.
 *
 * <p>This class provides reusable, well-documented regex patterns for common validation scenarios.</p>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ValidationPatterns {

    /**
     * Pattern for person names (first name, last name, etc.) supporting international characters.
     *
     * <p>Matches strings containing only:</p>
     * <ul>
     *   <li>Unicode letters (\p{L}) - includes all letter categories from any language</li>
     *   <li>Spaces</li>
     *   <li>Hyphens (-)</li>
     *   <li>Apostrophes (')</li>
     * </ul>
     *
     * <p><b>Valid examples:</b> "John", "Mary-Anne", "O'Brien", "Jean-François",
     * "Müller", "José María", "Björk", "Владимир"</p>
     * <p><b>Invalid examples:</b> "John123", "Mary@Smith", "Test_Name"</p>
     */
    public static final String PERSON_NAME = "^[\\p{L}\\s'-]+$";
}