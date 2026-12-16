package az.goalland.service;

import az.goalland.dto.CreateReservationRequest;
import az.goalland.dto.ReservationResponse;

public interface ReservationService {
    public ReservationResponse create(CreateReservationRequest request);
}
