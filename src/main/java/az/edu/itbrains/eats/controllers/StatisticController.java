package az.edu.itbrains.eats.controllers;

import az.edu.itbrains.eats.models.Statistic;
import az.edu.itbrains.eats.services.StatisticService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/statistics")
public class StatisticController {
    private final StatisticService service;

    public StatisticController(StatisticService service) {
        this.service = service;
    }

    @GetMapping
    public Statistic get() {
        return service.get();
    }

    @PutMapping
    public Statistic update(@RequestBody Statistic s) {
        return service.update(s);
    }
}