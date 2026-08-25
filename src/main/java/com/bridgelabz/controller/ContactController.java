package com.bridgelabz.controller;

import com.bridgelabz.model.Address;
import com.bridgelabz.model.Contact;
import com.bridgelabz.service.AddressService;
import com.bridgelabz.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/contact")
public class ContactController {

    @Autowired
    private ContactService contactService;
    @PostMapping("/contact/add")
    public int addContact(@RequestBody Contact contact)
    {
        return contactService.addContact(contact);
    }

    @GetMapping("/contact/get/{id}")
    public Contact getContact(@PathVariable("id") int id)
    {
        return contactService.getContact(id);
    }

    @GetMapping("/contact/getAll")
    public List<Contact> getAllContact()
    {
        return contactService.getAllContacts();
    }

    @PutMapping("/contact/update/{id}")
    public int updateContact(@PathVariable("id") int id,@RequestBody Contact contact)
    {
        return contactService.updateContact(id,contact);
    }
    @DeleteMapping("/contact/delete/{id}")
    public int deleteContact(@PathVariable("id") int id)
    {
        return contactService.deleteContact(id);
    }

    @GetMapping("/contact/search")
    public List<Contact> searchContact(@RequestParam("name") String name)
    {
        return contactService.searchContact(name);
    }
}
