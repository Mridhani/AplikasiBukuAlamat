/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author acer
 */
public class Contact {
    private int id;
    private String name;
    private String phone;
    private String email;
    private String category;

    public Contact(int id, String name, String phone, String email, String category) {
        this.id = id; this.name = name; this.phone = phone; this.email = email; this.category = category;
    }
    public Contact(String name, String phone, String email, String category) {
        this(-1, name, phone, email, category);
    }

    // getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    @Override
    public String toString() {
        // yang tampil di JList
        return name + "  —  " + phone;
    }
    
}
