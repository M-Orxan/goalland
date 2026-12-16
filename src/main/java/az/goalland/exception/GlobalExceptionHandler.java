package az.goalland.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Locale;

@Slf4j
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {
    private final MessageSource messageSource;

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleResourceNotFoundException(ResourceNotFoundException ex,
                                                                    HttpServletRequest request) {
        ErrorCode errorCode = ex.getErrorCode();
        String message = messageSource.getMessage(errorCode.getMessageKey(), null, Locale.ENGLISH);

        ApiError apiError = new ApiError(
                Timestamp.from(Instant.now()),
                errorCode.getStatus().value(),
                errorCode.getCode(),
                message,
                request.getRequestURI(),
                null);

        return ResponseEntity.status(errorCode.getStatus()).body(apiError);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleOtherException(Exception ex,
                                                         HttpServletRequest request) {
        log.error("Unhandled exception on {} {}", request.getMethod(), request.getRequestURI(), ex);
        ApiError apiError = new ApiError(
                Timestamp.from(Instant.now()),
                500,
                "Internal Server exception",
                "Internal Server exception occured",
                request.getRequestURI(),
                null);

        return ResponseEntity.status(500).body(apiError);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                 HttpServletRequest request) {
        ErrorCode errorCode = ErrorCode.VALIDATION_ERROR;
        String message = messageSource.getMessage(errorCode.getMessageKey(), null, Locale.ENGLISH);
        List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> new FieldError(error.getField(), error.getDefaultMessage()))
                .toList();

        ApiError apiError = new ApiError(
                Timestamp.from(Instant.now()),
                errorCode.getStatus().value(),
                errorCode.getCode(),
                message,
                request.getRequestURI(),
                fieldErrors);

        return ResponseEntity.status(errorCode.getStatus()).body(apiError);
    }

    @ExceptionHandler(InvalidPhoneFormatException.class)
    public ResponseEntity<ApiError> handleInvalidPhoneFormatExceptionException(InvalidPhoneFormatException ex,
                                                                               HttpServletRequest request) {
        ErrorCode errorCode = ex.getErrorCode();
        String message = messageSource.getMessage(errorCode.getMessageKey(), null, Locale.ENGLISH);

        ApiError apiError = new ApiError(
                Timestamp.from(Instant.now()),
                errorCode.getStatus().value(),
                errorCode.getCode(),
                message,
                request.getRequestURI(),
                null);

        return ResponseEntity.status(errorCode.getStatus()).body(apiError);
    }

    @ExceptionHandler(PastDateOrTimeException.class)
    public ResponseEntity<ApiError> handlePastDateOrTimeException(PastDateOrTimeException ex,
                                                                  HttpServletRequest request) {
        ErrorCode errorCode = ex.getErrorCode();
        String message = messageSource.getMessage(errorCode.getMessageKey(), null, Locale.ENGLISH);

        ApiError apiError = new ApiError(
                Timestamp.from(Instant.now()),
                errorCode.getStatus().value(),
                errorCode.getCode(),
                message,
                request.getRequestURI(),
                null);

        return ResponseEntity.status(errorCode.getStatus()).body(apiError);
    }

    @ExceptionHandler(FieldNotInBranchException.class)
    public ResponseEntity<ApiError> handleFieldNotInBranchException(FieldNotInBranchException ex,
                                                                    HttpServletRequest request) {
        ErrorCode errorCode = ex.getErrorCode();
        String message = messageSource.getMessage(errorCode.getMessageKey(), null, Locale.ENGLISH);

        ApiError apiError = new ApiError(
                Timestamp.from(Instant.now()),
                errorCode.getStatus().value(),
                errorCode.getCode(),
                message,
                request.getRequestURI(),
                null);

        return ResponseEntity.status(errorCode.getStatus()).body(apiError);
    }

    @ExceptionHandler(InvalidReservationTimeException.class)
    public ResponseEntity<ApiError> handleInvalidReservationTimeException(InvalidReservationTimeException ex,
                                                                    HttpServletRequest request) {
        ErrorCode errorCode = ex.getErrorCode();
        String message = messageSource.getMessage(errorCode.getMessageKey(), null, Locale.ENGLISH);

        ApiError apiError = new ApiError(
                Timestamp.from(Instant.now()),
                errorCode.getStatus().value(),
                errorCode.getCode(),
                message,
                request.getRequestURI(),
                null);

        return ResponseEntity.status(errorCode.getStatus()).body(apiError);
    }

    @ExceptionHandler(FieldAlreadyReservedException.class)
    public ResponseEntity<ApiError> handleFieldAlreadyReservedException(FieldAlreadyReservedException ex,
                                                                        HttpServletRequest request) {
        ErrorCode errorCode = ex.getErrorCode();
        String message = messageSource.getMessage(errorCode.getMessageKey(), null, Locale.ENGLISH);

        ApiError apiError = new ApiError(
                Timestamp.from(Instant.now()),
                errorCode.getStatus().value(),
                errorCode.getCode(),
                message,
                request.getRequestURI(),
                null);

        return ResponseEntity.status(errorCode.getStatus()).body(apiError);
    }

    @ExceptionHandler(OutsideOperatingHoursException.class)
    public ResponseEntity<ApiError> handleOutsideOperatingHoursException(OutsideOperatingHoursException ex,
                                                                         HttpServletRequest request) {
        ErrorCode errorCode = ex.getErrorCode();
        String message = messageSource.getMessage(errorCode.getMessageKey(), null, Locale.ENGLISH);

        ApiError apiError = new ApiError(
                Timestamp.from(Instant.now()),
                errorCode.getStatus().value(),
                errorCode.getCode(),
                message,
                request.getRequestURI(),
                null);

        return ResponseEntity.status(errorCode.getStatus()).body(apiError);
    }

}
