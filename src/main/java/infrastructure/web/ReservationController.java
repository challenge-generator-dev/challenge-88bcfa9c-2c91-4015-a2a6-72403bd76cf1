// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import application.ReservationService;
import domain.Reservation;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public ResponseEntity<List<Reservation>> getAll() {
      throw new UnsupportedOperationException("TODO(reto): getAll");
    }

    @GetMapping("/room/{roomId}")
    public ResponseEntity<List<Reservation>> getByRoom(@PathVariable String roomId) {
      throw new UnsupportedOperationException("TODO(reto): GetMapping");
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<Reservation>> getByEmployee(@PathVariable String employeeId) {
      throw new UnsupportedOperationException("TODO(reto): GetMapping");
    }

    @PostMapping
    public ResponseEntity<Reservation> create(@RequestBody Reservation reservation) {
      throw new UnsupportedOperationException("TODO(reto): create");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservation> update(@PathVariable Long id, @RequestBody Reservation reservation) {
      throw new UnsupportedOperationException("TODO(reto): PutMapping");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
      throw new UnsupportedOperationException("TODO(reto): DeleteMapping");
    }
}