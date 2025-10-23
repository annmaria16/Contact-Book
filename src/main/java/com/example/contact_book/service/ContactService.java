package com.example.contact_book.service;

import com.example.contact_book.model.Contact;
import com.example.contact_book.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ContactService {
    
    @Autowired
    private ContactRepository contactRepository;
    
    public Contact createContact(Contact contact) {
        return contactRepository.save(contact);
    }
    
    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }
    
    public List<Contact> getAllContactsSorted() {
        return contactRepository.findAll()
                .stream()
                .sorted((c1, c2) -> c1.getName().compareToIgnoreCase(c2.getName()))
                .collect(Collectors.toList());
    }
    
    public List<Contact> searchContacts(String keyword, boolean sorted) {
        List<Contact> allContacts = sorted ? getAllContactsSorted() : getAllContacts();
        
        if (keyword == null || keyword.trim().isEmpty()) {
            return allContacts;
        }
        
        String searchTerm = keyword.toLowerCase().trim();
        return allContacts.stream()
                .filter(contact -> 
                    contact.getName().toLowerCase().contains(searchTerm) ||
                    contact.getPhoneNumber().toLowerCase().contains(searchTerm) ||
                    contact.getEmail().toLowerCase().contains(searchTerm)
                )
                .collect(Collectors.toList());
    }
    
    public Optional<Contact> getContactById(Long id) {
        return contactRepository.findById(id);
    }
    
    public Contact updateContact(Long id, Contact contactDetails) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found with id: " + id));
        
        contact.setName(contactDetails.getName());
        contact.setPhoneNumber(contactDetails.getPhoneNumber());
        contact.setEmail(contactDetails.getEmail());
        
        return contactRepository.save(contact);
    }
    
    public void deleteContact(Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found with id: " + id));
        contactRepository.delete(contact);
    }
}