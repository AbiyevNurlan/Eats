package az.edu.itbrains.eats.services.impl;

import az.edu.itbrains.eats.models.Menu;
import az.edu.itbrains.eats.repositories.MenuRepository;
import az.edu.itbrains.eats.services.MenuService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuServiceImpl implements MenuService {

    private final MenuRepository repo;



    @Override
    public List<Menu> getAll() {
        return repo.findAll();
    }

    @Override
    public Menu getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Menu not found"));
    }

    @Override
    public List<Menu> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    @Override
    public Menu create(Menu menu) {
        return repo.save(menu);
    }

    @Override
    public Menu update(Long id, Menu menu) {
        Menu e = getById(id);
        e.setName(menu.getName());
        e.setCategory(menu.getCategory());
        e.setSubCategory(menu.getSubCategory());
        e.setDescription(menu.getDescription());
        e.setPrice(menu.getPrice());
        e.setImageUrl(menu.getImageUrl());
        e.setFeatured(menu.isFeatured());
        return repo.save(e);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
