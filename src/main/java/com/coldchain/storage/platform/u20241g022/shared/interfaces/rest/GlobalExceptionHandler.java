package com.coldchain.storage.platform.u20241g022.shared.interfaces.rest;

import com.iucn.biodiversity.platform.u201621873.shared.application.result.ApplicationError;
import com.iucn.biodiversity.platform.u201621873.shared.domain.exceptions.DomainException;
import com.iucn.biodiversity.platform.u201621873.shared.interfaces.rest.transform.ProblemDetailFromApplicationErrorAssembler;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.text.MessageFormat;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/**
 * Global exception handler for the REST API.
 *
 * <p>Provides centralized exception handling, ensuring that every failure is translated into a
 * consistent and localized RFC 9457 ProblemDetail response according to the Accept-Language header.</p>
 *
 * @author u201621873
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String MESSAGES_BASENAME = "messages";

    /**
     * Handles validation exceptions raised by request payload bean validation.
     *
     * @param ex the validation exception from {@code @Valid} binding
     * @return error response with BAD_REQUEST status and detailed invalid parameters
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        var fieldErrors = ex.getBindingResult().getFieldErrors();
        var validationPrefix = resolveMessageOrDefault("validation.field.prefix", "Field");
        var errorDetails = fieldErrors.isEmpty()
                ? resolveMessageOrDefault("validation.request.failed", "Request validation failed")
                : fieldErrors.stream()
                        .map(error -> "%s %s: %s".formatted(
                                validationPrefix,
                                error.getField(),
                                toLocalizedFieldMessage(error)))
                        .reduce((a, b) -> a + "; " + b)
                        .orElse(resolveMessageOrDefault("validation.request.failed", "Request validation failed"));

        var invalidParams = fieldErrors.stream()
                .map(error -> Map.of(
                        "field", error.getField(),
                        "message", toLocalizedFieldMessage(error)))
                .toList();

        var applicationError = ApplicationError.validationError("request-body", errorDetails);
        var problemDetail = ProblemDetailFromApplicationErrorAssembler.toProblemDetailFromApplicationError(applicationError);
        if (!invalidParams.isEmpty()) {
            problemDetail.setProperty("invalidParams", invalidParams);
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problemDetail);
    }

    /**
     * Handles domain exceptions raised by business rules, translating them locally.
     *
     * @param ex the domain exception
     * @return error response with the status mapped from the domain error code
     */
    @ExceptionHandler(DomainException.class)
    public ResponseEntity<ProblemDetail> handleDomainException(DomainException ex) {
        var applicationError = new ApplicationError(ex.getErrorCode(), ex.getMessage());
        return ProblemDetailFromApplicationErrorAssembler.toResponseFromApplicationError(applicationError);
    }

    /**
     * Handles unreadable request payloads such as malformed JSON, unknown enum values or
     * values that do not match the expected type.
     *
     * @param ex the message readability exception
     * @return error response with BAD_REQUEST status
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ProblemDetail> handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {
        var applicationError = ApplicationError.validationError(
                "request-body",
                resolveMessageOrDefault("error.malformed-request.message", "Malformed request body"));
        return ProblemDetailFromApplicationErrorAssembler.toResponseFromApplicationError(applicationError);
    }

    /**
     * Handles invalid request arguments such as a non-numeric path variable.
     *
     * @param ex the type mismatch exception
     * @return error response with BAD_REQUEST status
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ProblemDetail> handleMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException ex) {
        var applicationError = ApplicationError.validationError(
                ex.getName(),
                resolveMessageOrDefault("validation.request.argument", "request-argument"));
        return ProblemDetailFromApplicationErrorAssembler.toResponseFromApplicationError(applicationError);
    }

    /**
     * Handles illegal argument exceptions raised by domain value objects.
     *
     * @param ex the illegal argument exception
     * @return error response with BAD_REQUEST status
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ProblemDetail> handleIllegalArgumentException(IllegalArgumentException ex) {
        var applicationError = ApplicationError.validationError(
                resolveMessageOrDefault("validation.request.argument", "request-argument"),
                ex.getMessage() != null
                        ? ex.getMessage()
                        : resolveMessageOrDefault("validation.request.failed", "Request validation failed"));
        return ProblemDetailFromApplicationErrorAssembler.toResponseFromApplicationError(applicationError);
    }

    /**
     * Handles unexpected runtime exceptions not caught by specific handlers.
     *
     * @param ex the unhandled runtime exception
     * @return error response with INTERNAL_SERVER_ERROR status
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ProblemDetail> handleRuntimeException(RuntimeException ex) {
        var applicationError = ApplicationError.unexpected(
                resolveMessageOrDefault("error.unexpected.context", "global-exception-handler"),
                ex.getMessage() != null ? ex.getMessage() : "An unexpected error occurred");
        return ProblemDetailFromApplicationErrorAssembler.toResponseFromApplicationError(applicationError);
    }

    /**
     * Handles all other exceptions not matched by specific handlers.
     *
     * @param ex the exception
     * @return error response with INTERNAL_SERVER_ERROR status
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> handleException(Exception ex) {
        var applicationError = ApplicationError.unexpected(
                resolveMessageOrDefault("error.unexpected.context", "global-exception-handler"),
                ex.getMessage() != null ? ex.getMessage() : "An unexpected error occurred");
        return ProblemDetailFromApplicationErrorAssembler.toResponseFromApplicationError(applicationError);
    }

    private String toLocalizedFieldMessage(FieldError error) {
        var constraintKey = toConstraintMessageKey(error.getCode());
        var localized = resolveMessageOrNull(constraintKey);
        var messageArguments = toMessageArguments(error);
        if (localized != null) {
            try {
                return MessageFormat.format(localized, messageArguments);
            } catch (Exception ex) {
                return localized;
            }
        }
        if (messageArguments.length > 0) {
            try {
                return MessageFormat.format(
                        error.getDefaultMessage() != null ? error.getDefaultMessage() : "Invalid value",
                        messageArguments);
            } catch (Exception ex) {
                return error.getDefaultMessage() != null ? error.getDefaultMessage() : "Invalid value";
            }
        }
        return error.getDefaultMessage() != null ? error.getDefaultMessage() : "Invalid value";
    }

    private Object[] toMessageArguments(FieldError error) {
        var arguments = error.getArguments();
        if (arguments == null || arguments.length <= 1) {
            return new Object[0];
        }
        return java.util.Arrays.copyOfRange(arguments, 1, arguments.length);
    }

    private String toConstraintMessageKey(String constraintCode) {
        if (constraintCode == null || constraintCode.isBlank()) {
            return "validation.rule.unknown";
        }
        var rule = constraintCode.contains(".")
                ? constraintCode.substring(constraintCode.lastIndexOf('.') + 1)
                : constraintCode;
        if (rule.endsWith(".message")) {
            rule = rule.substring(0, rule.length() - ".message".length());
        }
        return "validation.rule.".concat(rule.toLowerCase(java.util.Locale.ROOT));
    }

    private String resolveMessageOrNull(String key) {
        try {
            var bundle = ResourceBundle.getBundle(MESSAGES_BASENAME, LocaleContextHolder.getLocale());
            if (!bundle.containsKey(key)) {
                return null;
            }
            return bundle.getString(key);
        } catch (MissingResourceException ex) {
            return null;
        }
    }

    private String resolveMessageOrDefault(String key, String defaultValue, Object... args) {
        try {
            var bundle = ResourceBundle.getBundle(MESSAGES_BASENAME, LocaleContextHolder.getLocale());
            if (!bundle.containsKey(key)) {
                return defaultValue;
            }
            return MessageFormat.format(bundle.getString(key), args);
        } catch (MissingResourceException ex) {
            return defaultValue;
        }
    }
}
