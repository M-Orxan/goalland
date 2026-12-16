package az.goalland.dto;

import java.util.List;

public record FieldAvailabilityResponse(
        Long fieldId,
        String fieldName,
        boolean available
) {
}
