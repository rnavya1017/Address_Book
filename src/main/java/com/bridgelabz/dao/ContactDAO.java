package com.bridgelabz.dao;

import com.bridgelabz.model.Contact;
import com.bridgelabz.util.DBConnection;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

@Repository
public class ContactDAO {

    public int addContact(Contact contact)
    {
        String sql="INSERT INTO contact(name,phone,email) VALUES(?,?,?)";
        int result=0;
        try
        {
            Connection con= DBConnection.getConnection();
            PreparedStatement stmt=con.prepareStatement(sql);
            stmt.setString(1,contact.getName());
            stmt.setString(1,contact.getPhone());
            stmt.setString(1,contact.getEmail());
            result=stmt.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    public Contact getContact(int id) {

        String sql =
                "SELECT * FROM contact " +
                        "WHERE contact_id = ?";

        Contact contact = null;

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                contact = new Contact();

                contact.setContactId(
                        rs.getInt("contact_id")
                );
                contact.setName(
                        rs.getString("name")
                );

                contact.setPhone(
                        rs.getString("phone")
                );

                contact.setEmail(
                        rs.getString("email")
                );
            }


        } catch (Exception e) {

            e.printStackTrace();
        }

        return contact;
    }

    public List<Contact> getAllContacts() {

        String sql =
                "SELECT * FROM contact " +
                        "ORDER BY contact_id";

        List<Contact> contacts =
                new ArrayList<>();

        try {

            Class.forName("org.postgresql.Driver");

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {
                Contact contact =
                        new Contact();

                contact.setContactId(
                        rs.getInt("contact_id")
                );

                contact.setName(
                        rs.getString("name")
                );

                contact.setPhone(
                        rs.getString("phone")
                );

                contact.setEmail(
                        rs.getString("email")
                );

                contacts.add(contact);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return contacts;
    }

    // UPDATE CONTACT
    public int updateContact(
            int id,
            Contact contact) {

        String sql =
                "UPDATE contact " +
                        "SET name = ?, phone = ?, email = ? " +
                        "WHERE contact_id = ?";

        int result = 0;

        try {

            Class.forName("org.postgresql.Driver");

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setString(1, contact.getName());
            ps.setString(2, contact.getPhone());
            ps.setString(3, contact.getEmail());
            ps.setInt(4, id);

            result = ps.executeUpdate();

            ps.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return result;
    }

    // DELETE CONTACT
    public int deleteContact(int id) {

        String sql =
                "DELETE FROM contact " +
                        "WHERE contact_id = ?";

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


    // SEARCH CONTACT
    public List<Contact> searchContact(
            String name) {

        String sql =
                "SELECT * FROM contact " +
                        "WHERE name ILIKE ?";

        List<Contact> contacts =
                new ArrayList<>();

        try {

            Class.forName("org.postgresql.Driver");

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    connection.prepareStatement(sql);

            ps.setString(1, "%" + name + "%");

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Contact contact =
                        new Contact();

                contact.setContactId(
                        rs.getInt("contact_id")
                );

                contact.setName(
                        rs.getString("name")
                );

                contact.setPhone(
                        rs.getString("phone")
                );

                contact.setEmail(
                        rs.getString("email")
                );

                contacts.add(contact);
            }

            rs.close();
            ps.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return contacts;
    }

}



