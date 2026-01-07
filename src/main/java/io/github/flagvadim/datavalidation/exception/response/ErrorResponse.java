package io.github.flagvadim.datavalidation.exception.response;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public record ErrorResponse(
        String message,
        List<String> details,
        LocalDateTime timestamp
) {
    public ErrorResponse(String message) {
        this(message, new ArrayList<>(), LocalDateTime.now());
    }
}