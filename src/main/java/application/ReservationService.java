package application;

import domain.ConflictException;
import domain.Reservation;
import infrastructure.persistence.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = Objects.requireNonNull(reservationRepository, "ReservationRepository cannot be null");
    }

    @Transactional
    public Reservation createReservation(Reservation reservation) {
        validateRoomCapacity(reservation);
        checkForConflicts(reservation);
        return reservationRepository.save(reservation);
    }

    private void validateRoomCapacity(Reservation reservation) {
        if (reservation.attendeesCount() > 10) {
            throw new ConflictException(reservation.roomId(), 10);
        }
    }

    private void checkForConflicts(Reservation newReservation) {
        List<Reservation> existingReservations = reservationRepository.findByRoomId(newReservation.roomId());

        existingReservations.forEach(existing -> {
            if (newReservation.overlapsWith(existing)) {
                throw new ConflictException(
                    newReservation.roomId(),
                    existing.startTime(),
                    existing.endTime()
                );
            }
        });
    }

    public List<Reservation> getReservationsByRoom(String roomId) {
        return reservationRepository.findByRoomId(roomId);
    }

    public List<Reservation> getReservationsByEmployee(String employeeId) {
        return reservationRepository.findByUserId(employeeId);
    }
}