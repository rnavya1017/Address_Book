package com.bridgelabz.service;

import com.bridgelabz.dao.ContactDAO;
import com.bridgelabz.model.Contact;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ContactService   {
    @Autowired
    private ContactDAO contactDAO;

    public int addContact(Contact contact)
    {
       return contactDAO.addContact(contact);
    }
    public Contact getContact(int id)
    {
        return contactDAO.getContact(id);
    }
    public List<Contact> getAllContacts()
    {
        return  contactDAO.getAllContacts();
    }
    public int updateContact(int id,Contact contact)
    {
        return contactDAO.updateContact(id,contact);
    }
    public int deleteContact(int id)
    {
        return contactDAO.deleteContact(id);

    }
    public List<Contact> searchContact(String name)
    {
        return contactDAO.searchContact(name);
    }
}
