package az.edu.itbrains.eats.services;

import az.edu.itbrains.eats.models.Blog;

import java.util.List;

public interface BlogService {
    List<Blog> getAll();
    Blog getById(Long id);
    Blog getBySlug(String slug);
    Blog create(Blog blog);
    Blog update(Long id, Blog blog);
    void delete(Long id);
}
