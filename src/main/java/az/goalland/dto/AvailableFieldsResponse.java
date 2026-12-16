package az.goalland.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record AvailableFieldsResponse(
        List<FieldResponse> fields,
        LocalDate reservationDate,
        LocalTime reservationTime,
        String message
) {
}
