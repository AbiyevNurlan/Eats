package az.edu.itbrains.eats.controllers;

import az.edu.itbrains.eats.models.Reservation;
import az.edu.itbrains.eats.services.ReservationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @PostMapping
    public Reservation create(@RequestBody Reservation r) {
        return service.create(r);
    }

    @GetMapping
    public List<Reservation> all() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Reservation get(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/confirm/{id}")
    public Reservation confirm(@PathVariable Long id) {
        return service.confirm(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}