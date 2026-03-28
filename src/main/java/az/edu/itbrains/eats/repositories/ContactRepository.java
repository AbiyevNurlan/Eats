package az.edu.itbrains.eats.repositories;

import az.edu.itbrains.eats.models.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ContactRepository extends JpaRepository<ContactMessage, Long> { }