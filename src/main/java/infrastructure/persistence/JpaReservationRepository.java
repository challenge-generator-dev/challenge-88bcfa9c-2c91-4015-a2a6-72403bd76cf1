package infrastructure.persistence;

import domain.Reservation;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador de persistencia de reservas. Delega en el repositorio Spring Data
 * ({@link ReservationRepository}), que pertenece a la capa de infraestructura.
 */
@Component
public class JpaReservationRepository {

    private final ReservationRepository springDataRepository;

    public JpaReservationRepository(ReservationRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    public Reservation save(Reservation reservation) {
        return springDataRepository.save(reservation);
    }

    public List<Reservation> findByRoomId(String roomId) {
        return springDataRepository.findByRoomId(roomId);
    }

    public List<Reservation> findByUserId(String userId) {
        return springDataRepository.findByUserId(userId);
    }

    public List<Reservation> findAll() {
        return springDataRepository.findAll();
    }

    public Optional<Reservation> findById(Long id) {
        return springDataRepository.findById(id);
    }

    public boolean existsById(Long id) {
        return springDataRepository.existsById(id);
    }

    public void deleteById(Long id) {
        springDataRepository.deleteById(id);
    }
}