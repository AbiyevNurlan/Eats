package az.edu.itbrains.eats.controllers.dashboard;

import az.edu.itbrains.eats.models.Tble;
import az.edu.itbrains.eats.services.TbleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/tables")
@RequiredArgsConstructor
public class TbleDashboardController {

    private final TbleService tableService;

    @GetMapping
    public String showTables(Model model) {
        model.addAttribute("tables", tableService.getAll());
        return "dashboard/tables";
    }

    @GetMapping("/new")
    public String newTableForm(Model model) {
        model.addAttribute("table", new Tble());
        return "dashboard/table-form";
    }

    @PostMapping
    public String createTable(@ModelAttribute Tble table, RedirectAttributes redirectAttributes) {
        try {
            tableService.create(table);
            redirectAttributes.addFlashAttribute("success", "Masa əlavə edildi!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Xəta: " + e.getMessage());
        }
        return "redirect:/admin/tables";
    }

    @GetMapping("/{id}/edit")
    public String editTableForm(@PathVariable Long id, Model model) {
        model.addAttribute("table", tableService.getById(id));
        return "dashboard/table-form";
    }

    @PostMapping("/{id}")
    public String updateTable(@PathVariable Long id, @ModelAttribute Tble table,
                              RedirectAttributes redirectAttributes) {
        try {
            tableService.update(id, table);
            redirectAttributes.addFlashAttribute("success", "Masa yeniləndi!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Xəta: " + e.getMessage());
        }
        return "redirect:/admin/tables";
    }

    @GetMapping("/{id}/delete")
    public String deleteTable(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            tableService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Masa silindi!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Xəta: " + e.getMessage());
        }
        return "redirect:/admin/tables";
    }
}