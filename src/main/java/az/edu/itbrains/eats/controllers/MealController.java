package az.edu.itbrains.eats.controllers;

import az.edu.itbrains.eats.models.Meal;
import az.edu.itbrains.eats.repositories.MealRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MealController {


    private final MealRepository mealRepository;

    public MealController(MealRepository mealRepository) {
        this.mealRepository = mealRepository;
    }

    @GetMapping("/meals")
    public String mealsPage(Model model) {
        model.addAttribute("meals", mealRepository.findAll());
        return "meals";
    }

    @PostMapping("/meals")
    public String addMeal(@RequestParam String name, @RequestParam double price) {
        mealRepository.save(new Meal(name, price));
        return "redirect:/meals";
    }

    @GetMapping("/meals/delete/{id}")
    public String deleteMeal(@PathVariable Long id) {
        mealRepository.deleteById(id);
        return "redirect:/meals";
    }

    @GetMapping("/meals/edit/{id}")
    public String editMealForm(@PathVariable Long id, Model model) {
        Meal meal = mealRepository.findById(id).orElseThrow();
        model.addAttribute("meal", meal);
        return "edit-meal";
    }

    @PostMapping("/meals/update/{id}")
    public String updateMeal(@PathVariable Long id, @RequestParam String name, @RequestParam double price) {
        Meal meal = mealRepository.findById(id).orElseThrow();
        meal.setName(name);
        meal.setPrice(price);
        mealRepository.save(meal);
        return "redirect:/meals";
    }

}
