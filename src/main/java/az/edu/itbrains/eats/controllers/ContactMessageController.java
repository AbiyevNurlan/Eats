package az.edu.itbrains.eats.controllers;

import az.edu.itbrains.eats.models.ContactMessage;
import az.edu.itbrains.eats.services.ContactService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactMessageController {
    private final ContactService service;

    public ContactMessageController(ContactService service) {
        this.service = service;
    }

    @PostMapping
    public ContactMessage create(@RequestBody ContactMessage m) {
        return service.create(m);
    }

    @GetMapping
    public List<ContactMessage> all() {
        return service.getAll();
    }

    @PutMapping("/mark-read/{id}")
    public void markRead(@PathVariable Long id) {
        service.markRead(id);
    }
}