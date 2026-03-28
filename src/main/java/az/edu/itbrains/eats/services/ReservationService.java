package az.edu.itbrains.eats.services;

import az.edu.itbrains.eats.models.Reservation;

import java.util.List;

public interface ReservationService {
    Reservation create(Reservation reservation);
    List<Reservation> getAll();
    Reservation getById(Long id);
    Reservation confirm(Long id);
    void delete(Long id);
}
