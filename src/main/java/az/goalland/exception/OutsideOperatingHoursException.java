package az.goalland.exception;

import lombok.Getter;

@Getter
public class OutsideOperatingHoursException extends RuntimeException {
    private final ErrorCode errorCode;

    public OutsideOperatingHoursException(ErrorCode errorCode) {
        super(errorCode.name());
        this.errorCode = errorCode;
    }
}
