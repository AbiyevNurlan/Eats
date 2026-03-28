package az.edu.itbrains.eats.repositories;

import az.edu.itbrains.eats.models.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface MenuRepository extends JpaRepository<Menu, Long> {
    List<Menu> findByCategory(String category);
    List<Menu> findBySubCategory(String subCategory);
    List<Menu> findByFeaturedTrue();
}

