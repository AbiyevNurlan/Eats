package az.edu.itbrains.eats.repositories;


import az.edu.itbrains.eats.models.Blog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Blog, Long> {
    Blog findBySlug(String slug);
}