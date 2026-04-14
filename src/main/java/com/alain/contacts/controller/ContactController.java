package com.alain.contacts.controller;



import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.alain.contacts.model.Contact;
import com.alain.contacts.model.TeleNetwork;
import com.alain.contacts.repository.ContactRepository;
import com.alain.contacts.repository.TeleNetworkRepository;

import java.util.List;

@Controller
public class ContactController {
    
    private final ContactRepository repo;
    private final TeleNetworkRepository teleNetworkRepository;
    
    public ContactController(ContactRepository repo, TeleNetworkRepository teleNetworkRepository) {
        this.repo = repo;
        this.teleNetworkRepository = teleNetworkRepository;
    }
    
    @GetMapping("/")
    public String welcome() {
        return "welcome";
    }
    
    @GetMapping("/contact/add")
    public String addContact(Model model) {
        model.addAttribute("contact", new Contact());
        model.addAttribute("networks", teleNetworkRepository.findAll());
        return "contact/addNew";
    }
    
    @PostMapping("/save")
    public String saveContact(@ModelAttribute Contact contact) {
        repo.save(contact);
        return "redirect:/contact/list";
    }
    @GetMapping("/contact/list")
    public String showContact(Model model) {
        List<Contact> contact = repo.findAll(Sort.by("name").ascending());
        
        // Debug output
        System.out.println("=== CONTACTS FOUND: " + contact.size() + " ===");
        for (Contact c : contact) {
            System.out.println("ID: " + c.getId() + 
                              ", Name: " + c.getName() + 
                              ", Phone: " + c.getPhone() +
                              ", Network: " + (c.getNetwork() != null ? c.getNetwork().getNetname() : "null"));
        }
        
        System.out.println("=== NETWORKS FOUND: " + teleNetworkRepository.count() + " ===");
        for (TeleNetwork n : teleNetworkRepository.findAll()) {
            System.out.println("Network ID: " + n.getId() + ", Name: " + n.getNetname());
        }
        
        model.addAttribute("contacts", contact);
        return "contact/list";
    }
    
    @GetMapping("/contact/delete/{id}")
    public String deleteContact(@PathVariable int id) {
        repo.deleteById(id);
        return "redirect:/contact/list";
    }
    
    @GetMapping("/contact/edit/{id}")
    public String editContact(@PathVariable int id, Model model) {
        model.addAttribute("contact", repo.findById(id).orElse(null));
        model.addAttribute("networks", teleNetworkRepository.findAll());
        return "contact/edit";
    }
    
    @PostMapping("/contact/update")
    public String updateContact(@ModelAttribute Contact contact) {
        repo.save(contact);
        return "redirect:/contact/list";
    }
}