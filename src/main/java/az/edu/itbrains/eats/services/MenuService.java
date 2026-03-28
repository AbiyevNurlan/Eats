package az.edu.itbrains.eats.services;

import az.edu.itbrains.eats.models.Menu;

import java.util.List;

public interface MenuService {
    List<Menu> getAll();
    Menu getById(Long id);
    List<Menu> getByCategory(String category);
    Menu create(Menu menu);
    Menu update(Long id, Menu menu);
    void delete(Long id);
}

