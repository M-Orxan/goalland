package az.goalland.service.impl;

import az.goalland.config.BusinessHoursProperties;
import az.goalland.dto.*;
import az.goalland.entity.Branch;
import az.goalland.entity.FootballField;
import az.goalland.entity.Reservation;
import az.goalland.enums.ReservationStatus;
import az.goalland.exception.ErrorCode;
import az.goalland.exception.ResourceNotFoundException;
import az.goalland.mapper.BranchMapper;
import az.goalland.mapper.FootballFieldMapper;
import az.goalland.repository.BranchRepository;
import az.goalland.repository.FootballFieldRepository;
import az.goalland.repository.ReservationRepository;
import az.goalland.service.AvailabilityService;
import az.goalland.validation.ReservationTimeValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AvailabilityServiceImpl implements AvailabilityService {
    private final BranchRepository branchRepository;
    private final FootballFieldRepository footballFieldRepository;
    private final ReservationRepository reservationRepository;
    private final FootballFieldMapper footballFieldMapper;
    private final ReservationTimeValidator reservationTimeValidator;
    private final MessageSource messageSource;
    private final Clock clock;
    private final BusinessHoursProperties businessHoursProperties;

    @Override
    public AvailableFieldsResponse getAvailableFields(Long branchId, LocalDate date, LocalTime time) {

        if (!branchRepository.existsById(branchId)) {
            throw new ResourceNotFoundException(ErrorCode.BRANCH_NOT_FOUND);
        }

        reservationTimeValidator.validate(date, time);

        List<FootballField> fields = footballFieldRepository.findByBranchIdOrderByFieldNumber(branchId);
        Set<Long> reservedFieldIds = reservationRepository.findReservedFieldIds(branchId, date, time, ReservationStatus.CONFIRMED);

        List<FootballField> availableFields = fields.stream()
                .filter(field -> !reservedFieldIds.contains(field.getId())).toList();

        String message = availableFields.isEmpty() ? messageSource.getMessage("no.available.fields", null, Locale.ENGLISH) : "null";


        return new AvailableFieldsResponse(
                footballFieldMapper.toResponseList(availableFields),
                date,
                time,
                message
        );
    }

    @Override
    public DailyAvailabilityResponse getDailyAvailability(Long branchId, LocalDate date) {
        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorCode.BRANCH_NOT_FOUND));


        List<FootballField> fields = footballFieldRepository.findByBranchIdOrderByFieldNumber(branchId);

        Map<LocalTime, Set<Long>> busyByTime = reservationRepository
                .getReservationsByDateAndBranch(branchId, date).stream()
                .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED)
                .collect(Collectors.groupingBy(
                        Reservation::getReservationTime,
                        Collectors.mapping(r -> r.getField().getId(), Collectors.toSet())));

        LocalDateTime now = LocalDateTime.now(clock);
        LocalTime opening = businessHoursProperties.opening();
        LocalTime closing = businessHoursProperties.closing();

        List<SlotAvailabilityResponse> slots = new ArrayList<>();
        for (LocalTime slotTime = opening; !slotTime.isAfter(closing); slotTime = slotTime.plusHours(1)) {
            boolean past = LocalDateTime.of(date, slotTime).isBefore(now);
            Set<Long> busy = busyByTime.getOrDefault(slotTime, Set.of());

            List<FieldAvailabilityResponse> fieldResponses = fields.stream()
                    .map(f -> new FieldAvailabilityResponse(
                            f.getId(), f.getName(), !past && !busy.contains(f.getId())))
                    .toList();

            int availableCount = (int) fieldResponses.stream()
                    .filter(FieldAvailabilityResponse::available)
                    .count();

            slots.add(new SlotAvailabilityResponse(slotTime, past, availableCount, fieldResponses));

            if (slotTime.equals(LocalTime.of(23, 0))) {
                break;
            }
        }

        return new DailyAvailabilityResponse(branch.getId(), branch.getName(), date, fields.size(), slots);
    }
}
