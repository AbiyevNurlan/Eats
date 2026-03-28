package az.edu.itbrains.eats.services.impl;

import az.edu.itbrains.eats.models.Chef;
import az.edu.itbrains.eats.repositories.ChefRepository;
import az.edu.itbrains.eats.services.ChefService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChefServiceimpl implements ChefService {
    private final ChefRepository repo;

    public ChefServiceimpl(ChefRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Chef> getAll() {
        return repo.findAll();
    }

    @Override
    public Chef create(Chef chef) {
        return repo.save(chef);
    }

    @Override
    public Chef update(Long id, Chef chef) {
        Chef e = repo.findById(id).orElseThrow(() -> new RuntimeException("Chef not found"));
        e.setFullName(chef.getFullName());
        e.setPosition(chef.getPosition());
        e.setImageUrl(chef.getImageUrl());
        e.setDescription(chef.getDescription());
        return repo.save(e);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
