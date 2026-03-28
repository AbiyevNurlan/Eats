package az.edu.itbrains.eats.repositories;

import az.edu.itbrains.eats.models.Meal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MealRepository extends JpaRepository<Meal, Long> {
}
