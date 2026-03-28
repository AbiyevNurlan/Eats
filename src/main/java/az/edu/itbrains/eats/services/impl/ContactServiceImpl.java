package az.edu.itbrains.eats.services.impl;

import az.edu.itbrains.eats.models.ContactMessage;
import az.edu.itbrains.eats.repositories.ContactRepository;
import az.edu.itbrains.eats.services.ContactService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactServiceImpl implements ContactService {
    private final ContactRepository repo;

    public ContactServiceImpl(ContactRepository repo) {
        this.repo = repo;
    }

    @Override
    public ContactMessage create(ContactMessage message) {
        return repo.save(message);
    }

    @Override
    public List<ContactMessage> getAll() {
        return repo.findAll();
    }

    @Override
    public void markRead(Long id) {
        ContactMessage m = repo.findById(id).orElseThrow(() -> new RuntimeException("Message not found"));
        m.setReadFlag(true);
        repo.save(m);
    }
}



