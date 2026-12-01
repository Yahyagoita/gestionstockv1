
package com.gestionStocks.gestionStock.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidEntityException.class)
    public ResponseEntity<ErrorResponse> handleInvalidEntity(
            InvalidEntityException exception) {

        ErrorResponse response = new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                exception.getErrorCode().name(),
                exception.getErrorCode().getCode(),
                exception.getMessage(),
                exception.getErrors()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }
    public record ErrorResponse(
            LocalDateTime timestamp,
            int status,
            String errorCode,
            int errorCodeValue,
            String message,
            List<String> errors
    ) {}

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponseNotFound> handleEntityNotFound(
            EntityNotFoundException exception) {

        ErrorResponseNotFound responseNotFound = new ErrorResponseNotFound(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                exception.getErrorCode().name(),
                exception.getErrorCode().getCode(),
                exception.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(responseNotFound);
    }
    public record ErrorResponseNotFound(
            LocalDateTime timestamp,
            int status,
            String errorCode,
            int errorCodeValue,
            String message
    ) {}

}
