package az.goalland.service;

import az.goalland.dto.AvailableFieldsResponse;
import az.goalland.dto.DailyAvailabilityResponse;

import java.time.LocalDate;
import java.time.LocalTime;

public interface AvailabilityService {

     AvailableFieldsResponse getAvailableFields(Long branchId, LocalDate date, LocalTime time);

     DailyAvailabilityResponse getDailyAvailability(Long branchId, LocalDate date);
}
