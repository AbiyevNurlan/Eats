package az.edu.itbrains.eats.services;

import az.edu.itbrains.eats.models.ContactMessage;

import java.util.List;

public interface ContactService {
    ContactMessage create(ContactMessage message);

    List<ContactMessage> getAll();

    void markRead(Long id);
}
