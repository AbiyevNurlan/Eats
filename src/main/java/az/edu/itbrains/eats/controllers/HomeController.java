package az.edu.itbrains.eats.controllers;

import ch.qos.logback.core.model.Model;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor

public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index"; // index.html
    }

    @GetMapping("/about")
    public String about() {

        return "about.html"; // about.html
    }

    @GetMapping("/menu")
    public String menu() {
        return "menu"; // menu.html
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact"; // contact.html
    }

    @GetMapping("/reservation")
    public String reservation() {
        return "reservation"; // reservation.html
    }

    @GetMapping("/blog")
    public String blog() {
        return "blog"; // blog.html

    }
}
