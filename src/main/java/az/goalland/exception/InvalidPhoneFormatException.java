package az.goalland.exception;

import lombok.Getter;

@Getter
public class InvalidPhoneFormatException extends RuntimeException {

    private final ErrorCode errorCode;

    public InvalidPhoneFormatException(ErrorCode errorCode) {
        super(errorCode.name());
        this.errorCode=errorCode;
    }
}
