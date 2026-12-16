package az.goalland.service.impl;

import az.goalland.dto.CreateReservationRequest;
import az.goalland.dto.ReservationResponse;
import az.goalland.entity.Branch;
import az.goalland.entity.FootballField;
import az.goalland.entity.Reservation;
import az.goalland.exception.*;
import az.goalland.mapper.ReservationMapper;
import az.goalland.repository.BranchRepository;
import az.goalland.repository.FootballFieldRepository;
import az.goalland.repository.ReservationRepository;
import az.goalland.service.ReservationService;
import az.goalland.validation.ReservationTimeValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Clock;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final ReservationMapper reservationMapper;
    private final ReservationRepository reservationRepository;
    private final BranchRepository branchRepository;
    private final FootballFieldRepository footballFieldRepository;
    private final Clock clock;
    private final ReservationTimeValidator reservationTimeValidator;

    private static final Pattern PHONE = Pattern.compile("^[0-9+]+$");

    @Override
    public ReservationResponse create(CreateReservationRequest request) {

        if (!PHONE.matcher(request.customerPhone()).matches()) {
            throw new InvalidPhoneFormatException(ErrorCode.INVALID_PHONE);
        }

        reservationTimeValidator.validate(request.reservationDate(), request.reservationTime());

        Branch branch = branchRepository.findById(request.branchId())
                .orElseThrow(() -> new ResourceNotFoundException(ErrorCode.BRANCH_NOT_FOUND));
        FootballField field = footballFieldRepository.findById(request.fieldId())
                .orElseThrow(() -> new ResourceNotFoundException(ErrorCode.FOOTBALL_FIELD_NOT_FOUND));

        if (!field.getBranch().getId().equals(branch.getId())) {
            throw new FieldNotInBranchException(ErrorCode.FIELD_NOT_IN_BRANCH);
        }

        if (reservationRepository.existsReservationData(branch.getId(),
                field.getId(),request.reservationDate(),request.reservationTime())) {
            throw new FieldAlreadyReservedException(ErrorCode.FIELD_ALREADY_RESERVED);
        }


        Reservation reservation = reservationMapper.toEntity(request, clock);
        reservation.setField(field);
        reservation.setReservationNumber(generateReservationNumber(reservation.getReservationDate()));
        reservationRepository.save(reservation);
        return reservationMapper.toResponse(reservation);
    }

    private String generateReservationNumber(LocalDate reservationDate) {
        SecureRandom random = new SecureRandom();
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

        StringBuilder code = new StringBuilder(6);

        for (int i = 0; i < 6; i++) {
            code.append(chars.charAt(random.nextInt(chars.length())));
        }

        String reservationNumber = "GL-" + reservationDate.format(DateTimeFormatter.ofPattern("YYMMdd")) +
                "-" + code.toString();
        return reservationNumber;
    }
}

