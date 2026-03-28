package az.edu.itbrains.eats.controllers;

import az.edu.itbrains.eats.models.Menu;
import az.edu.itbrains.eats.services.MenuService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menus")
public class MenuController {
    private final MenuService service;

    public MenuController(MenuService service) {
        this.service = service;
    }


    @GetMapping
    public List<Menu> all() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Menu get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/category/{category}")
    public List<Menu> byCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    @PostMapping
    public Menu create(@RequestBody Menu m) {
        return service.create(m);
    }

    @PutMapping("/{id}")
    public Menu update(@PathVariable Long id, @RequestBody Menu m) {
        return service.update(id, m);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }


}
