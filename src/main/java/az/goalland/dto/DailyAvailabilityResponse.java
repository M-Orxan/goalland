package az.goalland.dto;

import java.time.LocalDate;
import java.util.List;

public record DailyAvailabilityResponse(
        Long branchId,
        String branchName,
        LocalDate date,
        int totalFields,
        List<SlotAvailabilityResponse> slots
) {
}
