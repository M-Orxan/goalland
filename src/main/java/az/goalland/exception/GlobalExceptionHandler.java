package az.goalland.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Locale;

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
                request.getRequestURI());

        return ResponseEntity.status(errorCode.getStatus()).body(apiError);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleOtherException(Exception ex,
                                                         HttpServletRequest request) {

        ApiError apiError = new ApiError(
                Timestamp.from(Instant.now()),
                500,
                "Internal Server exception",
                "Internal Server exception occured",
                request.getRequestURI());

        return ResponseEntity.status(500).body(apiError);
    }
}
