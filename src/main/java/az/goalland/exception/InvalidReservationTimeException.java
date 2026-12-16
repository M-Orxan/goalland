package az.goalland.exception;

import lombok.Getter;

@Getter
public class InvalidReservationTimeException extends RuntimeException {
    private final ErrorCode errorCode;

    public InvalidReservationTimeException(ErrorCode errorCode) {
        super(errorCode.name());
        this.errorCode = errorCode;
    }
}
