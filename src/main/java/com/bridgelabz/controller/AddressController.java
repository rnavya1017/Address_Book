package com.bridgelabz.controller;


import com.bridgelabz.model.Address;
import com.bridgelabz.service.AddressService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AddressController {

    @Autowired
    private AddressService addressService;


    @PostMapping("/address/add")
    public int addAddress(@RequestBody Address address)
    {
        return addressService.addAddress(address);
    }


    @GetMapping("/address/get/{id}")
    public Address getAddress(@PathVariable("id") int id)
    {
        return addressService.getAddress(id);
    }


    @GetMapping("/address/getAll/{contactId}")
    public List<Address> getAllAddresses(
            @PathVariable("contactId") int contactId)
    {
        return addressService.getAllAddresses(contactId);
    }


    @PutMapping("/address/update/{id}")
    public int updateAddress(
            @PathVariable("id") int id,
            @RequestBody Address address)
    {
        return addressService.updateAddress(id, address);
    }


    @DeleteMapping("/address/delete/{id}")
    public int deleteAddress(@PathVariable("id") int id)
    {
        return addressService.deleteAddress(id);
    }
}

