package az.edu.itbrains.eats.controllers;

import az.edu.itbrains.eats.models.Chef;
import az.edu.itbrains.eats.services.ChefService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chefs")
public class ChefController {
    private final ChefService service;

    public ChefController(ChefService service) {
        this.service = service;
    }

    @GetMapping
    public List<Chef> all() {
        return service.getAll();
    }

    @PostMapping
    public Chef create(@RequestBody Chef c) {
        return service.create(c);
    }

    @PutMapping("/{id}")
    public Chef update(@PathVariable Long id, @RequestBody Chef c) {
        return service.update(id, c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}