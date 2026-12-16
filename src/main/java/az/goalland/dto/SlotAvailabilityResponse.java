package az.goalland.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalTime;
import java.util.List;

public record SlotAvailabilityResponse(
        @JsonFormat(pattern = "HH:mm")
        LocalTime time,
        boolean past,
        int availableCount,
        List<FieldAvailabilityResponse> fields
) {
}
