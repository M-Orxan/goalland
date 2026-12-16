package az.goalland.exception;

public record FieldError(
        String fieldName,
        String message
) {
}
