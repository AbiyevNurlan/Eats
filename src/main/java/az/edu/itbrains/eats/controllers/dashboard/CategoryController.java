package az.edu.itbrains.eats.controllers.dashboard;

import az.edu.itbrains.eats.dtos.CategoryDto;
import az.edu.itbrains.eats.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/categories")
public class CategoryController {

    private final CategoryService categoryService;

    @Autowired
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public String showDashboard(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "dashboard/category-dashboard";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("category", new CategoryDto());
        return "dashboard/category-form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        CategoryDto dto = categoryService.getCategoryById(id);
        model.addAttribute("category", dto);
        return "dashboard/category-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute CategoryDto dto) {
        if (dto.getId() != null) {
            categoryService.updateCategory(dto.getId(), dto);
        } else {
            categoryService.createCategory(dto);
        }
        return "redirect:/admin/categories";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return "redirect:/admin/categories";
    }
}
