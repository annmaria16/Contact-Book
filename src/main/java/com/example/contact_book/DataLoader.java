package com.example.contact_book;

import com.example.contact_book.model.Contact;
import com.example.contact_book.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {
    
    @Autowired
    private ContactRepository contactRepository;
    
    @Override
    public void run(String... args) throws Exception {
        if (contactRepository.count() == 0) {
            
            contactRepository.save(new Contact("Bob Smith", "8765432109", "bob.smith@example.com"));
            contactRepository.save(new Contact("David Brown", "6543210987", "david.brown@example.com"));
            
            System.out.println("✅ Sample contacts loaded successfully!");
        }
    }
}