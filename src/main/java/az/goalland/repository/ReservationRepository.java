package az.goalland.repository;

import az.goalland.entity.Reservation;
import az.goalland.enums.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;


@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    @Query(value = """
            SELECT EXISTS (
                SELECT 1
                FROM reservations r
                LEFT JOIN football_fields f ON r.field_id = f.id
                LEFT JOIN branches b ON f.branch_id = b.id
                WHERE b.id = :branchId
                AND f.id = :fieldId
                And r.reservation_date = :reservationDate
                And r.reservation_time = :reservationTime
            )
            """, nativeQuery = true)
    boolean existsReservationData(
            @Param("branchId") Long branchId,
            @Param("fieldId") Long fieldId,
            @Param("reservationDate") LocalDate reservationDate,
            @Param("reservationTime") LocalTime reservationTime
    );

    @Query("""
                SELECT r.field.id
                FROM Reservation r
                WHERE r.field.branch.id = :branchId
                  AND r.reservationDate = :reservationDate
                  AND r.reservationTime = :reservationTime
                   AND r.status = :status
            """)
    Set<Long> findReservedFieldIds(
            @Param("branchId") Long branchId,
            @Param("reservationDate") LocalDate reservationDate,
            @Param("reservationTime") LocalTime reservationTime,
            @Param("status") ReservationStatus status
    );

    @Query("""
                SELECT r
                FROM Reservation r
                WHERE r.field.branch.id = :branchId
                  AND r.reservationDate = :reservationDate
            """)
    Set<Reservation> getReservationsByDateAndBranch(@Param("branchId") Long branchId,
                                                        @Param("reservationDate") LocalDate reservationDate);



}
