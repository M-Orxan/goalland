package az.goalland.exception;

import java.sql.Timestamp;
import java.util.List;

public record ApiError(
        Timestamp timestamp,
        int status,
        String code,
        String message,
        String path,
        List<FieldError> fieldErrors
) {
}
