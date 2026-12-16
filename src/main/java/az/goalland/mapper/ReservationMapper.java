package az.goalland.mapper;

import az.goalland.dto.CreateReservationRequest;
import az.goalland.dto.FieldResponse;
import az.goalland.dto.ReservationResponse;
import az.goalland.entity.FootballField;
import az.goalland.entity.Reservation;
import az.goalland.enums.ReservationStatus;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.time.Clock;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ReservationMapper {


    @Mapping(target = "branchId", source = "reservation.field.branch.id")
    @Mapping(target = "fieldId", source = "reservation.field.id")
    ReservationResponse toResponse(Reservation reservation);

    @Mapping(target = "reservationNumber",ignore = true)
    @Mapping(target = "status",constant = "CONFIRMED")
    @Mapping(target = "field",ignore = true)
    @Mapping(target = "createdAt",expression = "java(clock.instant())")
    Reservation toEntity(CreateReservationRequest request, @Context Clock clock);
}
