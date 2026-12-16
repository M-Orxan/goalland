package az.goalland.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
    BRANCH_NOT_FOUND("BRANCH_NOT_FOUND", HttpStatus.NOT_FOUND, "error.branch.notFound"),
    FOOTBALL_FIELD_NOT_FOUND("FOOTBALL_FIELD_NOT_FOUND", HttpStatus.NOT_FOUND, "error.football_field.notFound"),
    VALIDATION_ERROR("VALIDATION_ERROR", HttpStatus.BAD_REQUEST, "error.validation"),
    INVALID_PHONE("INVALID_PHONE",HttpStatus.BAD_REQUEST,"invalid-phone"),
    PAST_DATE_OR_TIME("PAST_DATE_OR_TIME",HttpStatus.BAD_REQUEST,"past-date-or-time"),
    FIELD_NOT_IN_BRANCH("FIELD_NOT_IN_BRANCH", HttpStatus.BAD_REQUEST, "field-not-in-branch"),
    FIELD_ALREADY_RESERVED("FIELD_ALREADY_RESERVED", HttpStatus.CONFLICT, "field-already-reserved"),
    INVALID_RESERVATION_TIME("INVALID_RESERVATION_TIME", HttpStatus.CONFLICT, "invalid-reservation-time"),
    OUTSIDE_OPERATING_HOURS("OUTSIDE_OPERATING_HOURS", HttpStatus.BAD_REQUEST, "outside-operating-hours");

    private final String code;
    private final HttpStatus status;
    private final String messageKey;

    ErrorCode(String code, HttpStatus status, String messageKey) {
        this.code = code;
        this.status = status;
        this.messageKey = messageKey;
    }
}
