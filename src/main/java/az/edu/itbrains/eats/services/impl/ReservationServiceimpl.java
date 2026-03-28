package az.edu.itbrains.eats.services.impl;

import az.edu.itbrains.eats.models.Reservation;
import az.edu.itbrains.eats.repositories.ReservationRepository;
import az.edu.itbrains.eats.services.ReservationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationServiceimpl implements ReservationService {

    private final ReservationRepository repo;
    public ReservationServiceimpl(ReservationRepository repo) { this.repo = repo; }

    @Override public Reservation create(Reservation reservation) { return repo.save(reservation); }
    @Override public List<Reservation> getAll() { return repo.findAll(); }
    @Override public Reservation getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Reservation not found"));
    }
    @Override public Reservation confirm(Long id) {
        Reservation r = getById(id);
        r.setConfirmed(true);
        return repo.save(r);
    }
    @Override public void delete(Long id) { repo.deleteById(id); }


}
