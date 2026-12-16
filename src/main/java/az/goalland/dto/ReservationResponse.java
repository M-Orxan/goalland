package az.goalland.dto;


import java.time.LocalDate;
import java.time.LocalTime;

public record ReservationResponse(
        Long id,
        String customerName,
        String customerPhone,
        Long branchId,
        Long fieldId,
        LocalDate reservationDate,
        LocalTime reservationTime
) {

}
