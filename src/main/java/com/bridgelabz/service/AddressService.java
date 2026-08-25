package com.bridgelabz.service;



import com.bridgelabz.dao.AddressDAO;
import com.bridgelabz.model.Address;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService {

    @Autowired
    private AddressDAO addressDAO;


    public int addAddress(Address address) {

        return addressDAO.addAddress(address);
    }


    public Address getAddress(int id) {

        return addressDAO.getAddress(id);
    }


    public List<Address> getAllAddresses(
            int contactId) {

        return addressDAO.getAddresses(
                contactId
        );
    }


    public int updateAddress(
            int id,
            Address address) {

        return addressDAO.updateAddress(
                id,
                address
        );
    }


    public int deleteAddress(int id) {

        return addressDAO.deleteAddress(id);
    }
}