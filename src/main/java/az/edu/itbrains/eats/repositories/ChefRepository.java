package az.edu.itbrains.eats.repositories;

import az.edu.itbrains.eats.models.Chef;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChefRepository extends JpaRepository<Chef, Long> { }