package io.github.flagvadim.datavalidation.exception.response;

import java.time.LocalDateTime;
import java.util.Map;

public record ValidationErrorResponse(
        String message,
        Map<String, String> errors,
        LocalDateTime timestamp
) {
    public ValidationErrorResponse(String message, Map<String, String> errors) {
        this(message, Map.copyOf(errors), LocalDateTime.now());
    }
}