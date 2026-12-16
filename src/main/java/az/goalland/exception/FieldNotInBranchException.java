package az.goalland.exception;

import lombok.Getter;

@Getter
public class FieldNotInBranchException extends RuntimeException {

    private final ErrorCode errorCode;

    public FieldNotInBranchException(ErrorCode errorCode) {
        super(errorCode.name());
        this.errorCode=errorCode;
    }
}
