/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Contact;
import java.util.ArrayList;

/**
 *
 * @author acer
 */
public class ContactManager {
    private ArrayList<Contact> contacts = new ArrayList<>();

    public void addContact(Contact c) {
        contacts.add(c);
    }

    public void updateContact(int index, Contact c) {
        contacts.set(index, c);
    }

    public void deleteContact(int index) {
        contacts.remove(index);
    }

    public ArrayList<Contact> getAllContacts() {
        return contacts;
    }
    
}
