package az.edu.itbrains.eats.controllers.dashboard;

import az.edu.itbrains.eats.models.Blog;
import az.edu.itbrains.eats.services.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/blogs")
public class BlogController {

    private final BlogService blogService;

    @Autowired
    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    // ✅ Blog siyahısı (dashboard görünüşü)
    @GetMapping
    public String showBlogDashboard(Model model) {
        model.addAttribute("blogs", blogService.getAll());
        return "dashboard/blog-dashboard";
    }

    // ✅ Yeni blog formu
    @GetMapping("/new")
    public String newBlogForm(Model model) {
        model.addAttribute("blog", new Blog());
        return "dashboard/blog-form";
    }

    // ✅ Blog redaktə formu
    @GetMapping("/edit/{id}")
    public String editBlogForm(@PathVariable Long id, Model model) {
        Blog blog = blogService.getById(id);
        model.addAttribute("blog", blog);
        return "dashboard/blog-form";
    }

    // ✅ Blogu yadda saxla (yeni və ya redaktə)
    @PostMapping("/save")
    public String saveBlog(@ModelAttribute Blog blog) {
        if (blog.getId() != null) {
            blogService.update(blog.getId(), blog);
        } else {
            blogService.create(blog);
        }
        return "redirect:/admin/blogs";
    }

    // ✅ Blogu sil
    @GetMapping("/delete/{id}")
    public String deleteBlog(@PathVariable Long id) {
        blogService.delete(id);
        return "redirect:/admin/blogs";
    }
    }