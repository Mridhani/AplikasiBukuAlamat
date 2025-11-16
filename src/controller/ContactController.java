/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Contact;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author acer
 */
public class ContactController {
    
    public ContactController() { DBHelper.initDB(); }

    public void addContact(Contact c) throws SQLException {
        String sql = "INSERT INTO contacts(name, phone, email, category) VALUES(?,?,?,?)";
        try (Connection con = DBHelper.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getName());
            ps.setString(2, c.getPhone());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getCategory());
            ps.executeUpdate();
        }
    }

    public void updateContact(Contact c) throws SQLException {
        String sql = "UPDATE contacts SET name=?, phone=?, email=?, category=? WHERE id=?";
        try (Connection con = DBHelper.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getName());
            ps.setString(2, c.getPhone());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getCategory());
            ps.setInt(5, c.getId());
            ps.executeUpdate();
        }
    }

    public void deleteContact(int id) throws SQLException {
        String sql = "DELETE FROM contacts WHERE id=?";
        try (Connection con = DBHelper.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); ps.executeUpdate();
        }
    }

    public ArrayList<Contact> getAllContacts() throws SQLException {
        ArrayList<Contact> list = new ArrayList<>();
        String sql = "SELECT * FROM contacts ORDER BY name COLLATE NOCASE";
        try (Connection con = DBHelper.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Contact(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("email"),
                    rs.getString("category")
                ));
            }
        }
        return list;
    }

    public ArrayList<Contact> searchContacts(String q) throws SQLException {
        ArrayList<Contact> list = new ArrayList<>();
        String sql = "SELECT * FROM contacts WHERE name LIKE ? OR phone LIKE ? ORDER BY name";
        try (Connection con = DBHelper.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            String like = "%" + q + "%";
            ps.setString(1, like); ps.setString(2, like);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Contact(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("category")
                    ));
                }
            }
        }
        return list;
    }

    public ArrayList<Contact> getByCategory(String category) throws SQLException {
        if (category == null || category.equalsIgnoreCase("All")) return getAllContacts();
        ArrayList<Contact> list = new ArrayList<>();
        String sql = "SELECT * FROM contacts WHERE category = ? ORDER BY name";
        try (Connection con = DBHelper.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, category);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Contact(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("category")
                    ));
                }
            }
        }
        return list;
    }
    
}
