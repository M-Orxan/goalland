package az.goalland.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
    BRANCH_NOT_FOUND("BRANCH_NOT_FOUND", HttpStatus.NOT_FOUND, "error.branch.notFound");

    private final String code;
    private final HttpStatus status;
    private final String messageKey;

    ErrorCode(String code, HttpStatus status, String messageKey) {
        this.code = code;
        this.status = status;
        this.messageKey = messageKey;
    }
}
