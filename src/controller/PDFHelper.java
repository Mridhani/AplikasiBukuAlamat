/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Contact;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.io.File;
import java.util.List;

/**
 *
 * @author acer
 */
public class PDFHelper {
    
    public static void exportToPDF(List<Contact> contacts, File file) throws Exception {
        try (PDDocument doc = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.LETTER);
            doc.addPage(page);

            PDPageContentStream cs = new PDPageContentStream(doc, page);
            cs.beginText();
            cs.setFont(PDType1Font.HELVETICA_BOLD, 16);
            cs.newLineAtOffset(50, 750);
            cs.showText("Daftar Kontak");
            cs.endText();

            cs.setFont(PDType1Font.HELVETICA, 11);
            float y = 720;
            for (Contact c : contacts) {
                if (y < 70) {
                    cs.close();
                    page = new PDPage(PDRectangle.LETTER);
                    doc.addPage(page);
                    cs = new PDPageContentStream(doc, page);
                    y = 750;
                }
                cs.beginText();
                cs.newLineAtOffset(50, y);
                String line = String.format("%-30s %-18s %-30s %-12s",
                        trunc(c.getName(),28), trunc(c.getPhone(),16), trunc(c.getEmail(),28), trunc(c.getCategory(),10));
                cs.showText(line);
                cs.endText();
                y -= 16;
            }
            cs.close();
            doc.save(file);
        }
    }

    private static String trunc(String s, int n){
        if (s==null) return "";
        return s.length()<=n ? s : s.substring(0,n-3)+"...";
    }
    
}
