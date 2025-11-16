/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Contact;
import java.io.*;
import java.util.ArrayList;

/**
 *
 * @author acer
 */
public class CSVHelper {
    
    public static void exportCSV(ArrayList<Contact> list, File file) throws Exception {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write("id,name,phone,email,category");
            bw.newLine();
            for (Contact c : list) {
                // escape comma by wrapping fields in quotes if necessary
                bw.write(c.getId()+","+escape(c.getName())+","+escape(c.getPhone())+","+escape(c.getEmail())+","+escape(c.getCategory()));
                bw.newLine();
            }
        }
    }

    public static ArrayList<Contact> importCSV(File file) throws Exception {
        ArrayList<Contact> result = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                // simple split by comma; assumes no embedded commas (for UTS this is fine)
                String[] s = line.split(",", -1);
                if (s.length >= 5) {
                    // id may be present or -1
                    int id = -1;
                    try { id = Integer.parseInt(s[0]); } catch (Exception ex) {}
                    String name = s[1];
                    String phone = s[2];
                    String email = s[3];
                    String cat = s[4];
                    result.add(new Contact(id, name, phone, email, cat));
                }
            }
        }
        return result;
    }

    private static String escape(String in){
        if (in == null) return "";
        return in.replace("\n"," ").replace("\r"," ").replace(",", " ");
    }   
}
