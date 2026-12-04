package com.domain.employees.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<Object> handleEmployeeNotFound(EmployeeNotFoundException ex, WebRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), null, request);
    }

    // Generic catch, unexpected error details are logged not returned to client.
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleUnexpected(Exception ex, WebRequest request) {
        log.error("Unexpected error", ex);
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred", null, request);
    }

    // @Valid request body fails validation
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                  HttpHeaders headers, HttpStatus status, WebRequest request) {
        List<ApiError.FieldErrorDetail> fieldErrors = ex.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> new ApiError.FieldErrorDetail(fieldError.getField(), fieldError.getDefaultMessage()))
                .sorted(Comparator.comparing(ApiError.FieldErrorDetail::field))
                .toList();
        return buildResponse(HttpStatus.BAD_REQUEST, "Validation failed", fieldErrors, request);
    }

    // Generic internal exception handler
    @Override
    protected ResponseEntity<Object> handleExceptionInternal(Exception ex, Object body,
                                                             HttpHeaders headers, HttpStatus status, WebRequest request) {
        ApiError apiError = createApiError(status, status.getReasonPhrase(), null, request);
        return super.handleExceptionInternal(ex, apiError, headers, status, request);
    }

    private ResponseEntity<Object> buildResponse(HttpStatus status, String message,
                                                 List<ApiError.FieldErrorDetail> fieldErrors, WebRequest request) {
        return ResponseEntity.status(status).body(createApiError(status, message, fieldErrors, request));
    }

    private ApiError createApiError(HttpStatus status, String message,
                                    List<ApiError.FieldErrorDetail> fieldErrors, WebRequest request) {
        String path = ((ServletWebRequest) request).getRequest().getRequestURI();
        return new ApiError(Instant.now(), status.value(), status.getReasonPhrase(), message, path, fieldErrors);
    }



}
