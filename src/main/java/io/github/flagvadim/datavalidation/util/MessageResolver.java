package io.github.flagvadim.datavalidation.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;

/**
 * Utility class for resolving localized messages from MessageSource.
 * Provides consistent message resolution across the application.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class MessageResolver {

    /**
     * Resolves localized messages with automatic brace stripping.
     * Supports both Bean Validation format ({key}) and plain format (key) for unified usage across layers.
     */
    public static String resolve(MessageSource messageSource, String messageKey, Object... args) {
        String cleanKey = stripBraces(messageKey);
        return messageSource.getMessage(cleanKey, args, LocaleContextHolder.getLocale());
    }

    private static String stripBraces(String messageKey) {
        if (messageKey != null && messageKey.startsWith("{") && messageKey.endsWith("}")) {
            return messageKey.substring(1, messageKey.length() - 1);
        }
        return messageKey;
    }
}