package com.bridgelabz.dao;

import com.bridgelabz.model.Address;
import com.bridgelabz.util.DBConnection;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AddressDAO {


    // ADD ADDRESS
    public int addAddress(Address address) {

        String sql =
                "INSERT INTO address " +
                        "(contact_id, street, city, state, pincode) " +
                        "VALUES (?, ?, ?, ?, ?)";

        int result = 0;

        try {

            Class.forName("org.postgresql.Driver");

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(
                    1,
                    address.getContactId()
            );

            ps.setString(
                    2,
                    address.getStreet()
            );

            ps.setString(
                    3,
                    address.getCity()
            );

            ps.setString(
                    4,
                    address.getState()
            );

            ps.setString(
                    5,
                    address.getPincode()
            );

            result = ps.executeUpdate();

            ps.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return result;
    }


    // GET ADDRESS
    public Address getAddress(int id) {

        String sql =
                "SELECT * FROM address " +
                        "WHERE address_id = ?";

        Address address = null;

        try {

            Class.forName("org.postgresql.Driver");

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                address = new Address();

                address.setAddressId(
                        rs.getInt("address_id")
                );

                address.setContactId(
                        rs.getInt("contact_id")
                );

                address.setStreet(
                        rs.getString("street")
                );

                address.setCity(
                        rs.getString("city")
                );

                address.setState(
                        rs.getString("state")
                );

                address.setPincode(
                        rs.getString("pincode")
                );
            }

            rs.close();
            ps.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return address;
    }


    // GET ALL ADDRESSES FOR CONTACT
    public List<Address> getAddresses(
            int contactId) {

        String sql =
                "SELECT * FROM address " +
                        "WHERE contact_id = ? " +
                        "ORDER BY address_id";

        List<Address> addresses =
                new ArrayList<>();

        try {

            Class.forName("org.postgresql.Driver");

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1, contactId);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Address address =
                        new Address();

                address.setAddressId(
                        rs.getInt("address_id")
                );

                address.setContactId(
                        rs.getInt("contact_id")
                );

                address.setStreet(
                        rs.getString("street")
                );

                address.setCity(
                        rs.getString("city")
                );

                address.setState(
                        rs.getString("state")
                );

                address.setPincode(
                        rs.getString("pincode")
                );

                addresses.add(address);
            }

            rs.close();
            ps.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return addresses;
    }


    // UPDATE ADDRESS
    public int updateAddress(
            int id,
            Address address) {

        String sql =
                "UPDATE address " +
                        "SET street = ?, city = ?, " +
                        "state = ?, pincode = ? " +
                        "WHERE address_id = ?";

        int result = 0;

        try {

            Class.forName("org.postgresql.Driver");

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setString(
                    1,
                    address.getStreet()
            );

            ps.setString(
                    2,
                    address.getCity()
            );

            ps.setString(
                    3,
                    address.getState()
            );

            ps.setString(
                    4,
                    address.getPincode()
            );

            ps.setInt(5, id);

            result = ps.executeUpdate();

            ps.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return result;
    }


    // DELETE ADDRESS
    public int deleteAddress(int id) {

        String sql =
                "DELETE FROM address " +
                        "WHERE address_id = ?";

        int result = 0;

        try {

            Class.forName("org.postgresql.Driver");

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1, id);

            result = ps.executeUpdate();

            ps.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return result;
    }
}
