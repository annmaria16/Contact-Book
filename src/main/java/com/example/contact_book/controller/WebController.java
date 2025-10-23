package com.example.contact_book.controller;

import com.example.contact_book.model.Contact;
import com.example.contact_book.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class WebController {
    
    @Autowired
    private ContactService contactService;
    
    @GetMapping("/")
    public String home(@RequestParam(required = false, defaultValue = "false") boolean sorted,
                       @RequestParam(required = false) String search,
                       Model model) {
        List<Contact> contacts;
        
        if (search != null && !search.trim().isEmpty()) {
            contacts = contactService.searchContacts(search, sorted);
        } else if (sorted) {
            contacts = contactService.getAllContactsSorted();
        } else {
            contacts = contactService.getAllContacts();
        }
        
        model.addAttribute("contacts", contacts);
        model.addAttribute("totalContacts", contactService.getAllContacts().size());
        model.addAttribute("filteredCount", contacts.size());
        model.addAttribute("contact", new Contact());
        model.addAttribute("sorted", sorted);
        model.addAttribute("search", search != null ? search : "");
        
        return "index";
    }
    
    @PostMapping("/contacts/add")
    public String addContact(@ModelAttribute Contact contact, 
                             @RequestParam(required = false, defaultValue = "false") boolean sorted,
                             @RequestParam(required = false) String search) {
        contactService.createContact(contact);
        String redirect = "redirect:/?sorted=" + sorted;
        if (search != null && !search.isEmpty()) {
            redirect += "&search=" + search;
        }
        return redirect;
    }
    
    @GetMapping("/contacts/delete/{id}")
    public String deleteContact(@PathVariable Long id, 
                                @RequestParam(required = false, defaultValue = "false") boolean sorted,
                                @RequestParam(required = false) String search) {
        contactService.deleteContact(id);
        String redirect = "redirect:/?sorted=" + sorted;
        if (search != null && !search.isEmpty()) {
            redirect += "&search=" + search;
        }
        return redirect;
    }
    
    @GetMapping("/contacts/edit/{id}")
    public String showEditForm(@PathVariable Long id, 
                               @RequestParam(required = false, defaultValue = "false") boolean sorted,
                               @RequestParam(required = false) String search,
                               Model model) {
        Contact contact = contactService.getContactById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found"));
        
        List<Contact> contacts;
        if (search != null && !search.trim().isEmpty()) {
            contacts = contactService.searchContacts(search, sorted);
        } else if (sorted) {
            contacts = contactService.getAllContactsSorted();
        } else {
            contacts = contactService.getAllContacts();
        }
        
        model.addAttribute("contact", contact);
        model.addAttribute("contacts", contacts);
        model.addAttribute("totalContacts", contactService.getAllContacts().size());
        model.addAttribute("filteredCount", contacts.size());
        model.addAttribute("editMode", true);
        model.addAttribute("sorted", sorted);
        model.addAttribute("search", search != null ? search : "");
        
        return "index";
    }
    
    @PostMapping("/contacts/update/{id}")
    public String updateContact(@PathVariable Long id, 
                                @ModelAttribute Contact contact,
                                @RequestParam(required = false, defaultValue = "false") boolean sorted,
                                @RequestParam(required = false) String search) {
        contactService.updateContact(id, contact);
        String redirect = "redirect:/?sorted=" + sorted;
        if (search != null && !search.isEmpty()) {
            redirect += "&search=" + search;
        }
        return redirect;
    }
}