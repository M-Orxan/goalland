package az.goalland.exception;

import lombok.Getter;

@Getter
public class FieldAlreadyReservedException extends RuntimeException {
    private final ErrorCode errorCode;

    public FieldAlreadyReservedException(ErrorCode errorCode) {
        super(errorCode.name());
        this.errorCode = errorCode;
    }
}
