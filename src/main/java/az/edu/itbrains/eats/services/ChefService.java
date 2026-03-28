package az.edu.itbrains.eats.services;

import az.edu.itbrains.eats.models.Chef;

import java.util.List;

public interface ChefService {
    List<Chef> getAll();

    Chef create(Chef chef);

    Chef update(Long id, Chef chef);

    void delete(Long id);
}
