package az.goalland.exception;

import java.sql.Timestamp;

public record ApiError(
        Timestamp timestamp,
        int status,
        String code,
        String message,
        String path
) {
}
