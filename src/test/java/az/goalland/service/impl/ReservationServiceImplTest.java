package az.goalland.service.impl;

import az.goalland.dto.CreateReservationRequest;
import az.goalland.exception.ErrorCode;
import az.goalland.exception.InvalidPhoneFormatException;
import az.goalland.mapper.ReservationMapper;
import az.goalland.repository.BranchRepository;
import az.goalland.repository.FootballFieldRepository;
import az.goalland.repository.ReservationRepository;
import az.goalland.validation.ReservationTimeValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalTime;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
class ReservationServiceImplTest {

    @Mock
    private ReservationMapper reservationMapper;
    @Mock
    private ReservationRepository reservationRepository;
    @Mock
    private BranchRepository branchRepository;
    @Mock
    private FootballFieldRepository footballFieldRepository;
    @Mock
    private Clock clock;
    @Mock
    private ReservationTimeValidator reservationTimeValidator;

    private ReservationServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new ReservationServiceImpl(
                reservationMapper,
                reservationRepository,
                branchRepository,
                footballFieldRepository,
                clock,
                reservationTimeValidator);
    }

    @Test
    void create_invalidPhone_throwsInvalidPhoneFormatException() {
        CreateReservationRequest request = new CreateReservationRequest(
                "Ali",
                "123-4567",
                1L,
                2L,
                LocalDate.of(2026, 12, 10),
                LocalTime.of(10, 0));

        assertThatThrownBy(() -> service.create(request))
                .isInstanceOf(InvalidPhoneFormatException.class)
                .extracting(ex -> ((InvalidPhoneFormatException) ex).getErrorCode())
                .isEqualTo(ErrorCode.INVALID_PHONE);

        verifyNoInteractions(reservationMapper, reservationRepository, branchRepository, footballFieldRepository);
    }
}
