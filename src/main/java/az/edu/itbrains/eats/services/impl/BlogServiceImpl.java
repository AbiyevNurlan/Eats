package az.edu.itbrains.eats.services.impl;

import az.edu.itbrains.eats.models.Blog;
import az.edu.itbrains.eats.repositories.BlogRepository;
import az.edu.itbrains.eats.services.BlogService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogServiceimpl implements BlogService {
    private final BlogRepository repo;
    public BlogServiceimpl (BlogRepository repo) { this.repo = repo; }

    @Override public List<Blog> getAll() { return repo.findAll(); }
    @Override public Blog getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Blog not found"));
    }
    @Override public Blog getBySlug(String slug) { return repo.findBySlug(slug); }
    @Override public Blog create(Blog blog) { return repo.save(blog); }
    @Override public Blog update(Long id, Blog blog) {
        Blog e = getById(id);
        e.setTitle(blog.getTitle());
        e.setContent(blog.getContent());
        e.setImageUrl(blog.getImageUrl());
        e.setSlug(blog.getSlug());
        return repo.save(e);
    }
    @Override public void delete(Long id) { repo.deleteById(id); }
}
