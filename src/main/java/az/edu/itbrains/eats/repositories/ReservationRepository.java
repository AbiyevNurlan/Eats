package az.edu.itbrains.eats.repositories;

import az.edu.itbrains.eats.models.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByConfirmed(boolean confirmed);
}