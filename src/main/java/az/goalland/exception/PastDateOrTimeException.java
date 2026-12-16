package az.goalland.exception;

import lombok.Getter;

@Getter
public class PastDateOrTimeException extends RuntimeException {
    private final ErrorCode errorCode;

    public PastDateOrTimeException(ErrorCode errorCode) {
        super(errorCode.name());
        this.errorCode = errorCode;
    }
}
