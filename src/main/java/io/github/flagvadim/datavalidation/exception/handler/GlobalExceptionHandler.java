package io.github.flagvadim.datavalidation.exception.handler;

import io.github.flagvadim.datavalidation.exception.duplicate.DuplicateException;
import io.github.flagvadim.datavalidation.exception.notfound.ResourceNotFoundException;
import io.github.flagvadim.datavalidation.exception.response.ErrorResponse;
import io.github.flagvadim.datavalidation.exception.response.ValidationErrorResponse;
import io.github.flagvadim.datavalidation.util.MessageResolver;
import io.github.flagvadim.datavalidation.validation.ValidationMessages;
import jakarta.validation.ConstraintViolationException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            String fieldName = error.getField();
            // Error message is already resolved by validator
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        String message = MessageResolver.resolve(messageSource, ValidationMessages.Error.VALIDATION_FAILED);
        ValidationErrorResponse response = new ValidationErrorResponse(message, errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ValidationErrorResponse> handleConstraintViolation(
            ConstraintViolationException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getConstraintViolations().forEach(violation -> {
            String propertyPath = violation.getPropertyPath().toString();
            String message = violation.getMessage();
            errors.put(propertyPath, message);
        });

        String message = MessageResolver.resolve(messageSource, ValidationMessages.Error.VALIDATION_FAILED);
        ValidationErrorResponse response = new ValidationErrorResponse(message, errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(
            ResourceNotFoundException ex) {
        ErrorResponse response = new ErrorResponse(ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(DuplicateException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateResource(
            DuplicateException ex) {
        ErrorResponse response = new ErrorResponse(ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    /**
     * Fallback handler for database-level constraint violations that bypass service validation.
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrityViolation(
            DataIntegrityViolationException ex) {

        String messageKey = ValidationMessages.Error.DATA_INTEGRITY;

        if (ex.getMessage().contains("Unique")) {
            messageKey = ValidationMessages.Error.DATA_INTEGRITY_UNIQUE;
        }

        String message = MessageResolver.resolve(messageSource, messageKey);
        ErrorResponse response = new ErrorResponse(message);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex) {
        String message = MessageResolver.resolve(messageSource, ValidationMessages.Error.INVALID_JSON);
        ErrorResponse response = new ErrorResponse(message);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        String message = MessageResolver.resolve(messageSource, ValidationMessages.Error.UNEXPECTED);
        ErrorResponse response = new ErrorResponse(message);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

}