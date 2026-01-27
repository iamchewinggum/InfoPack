package com.infopack;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

public class TestPDF {
    public static void createPDF(String userText, String outputPath) {
        try (PDDocument doc = new PDDocument()) {
            // Page settings
            float margin = 50;
            float yStart = 750;
            float fontSize = 12;
            float leading = 14.5f;
            float bottomMargin = 50;

            PDPage page = new PDPage();
            doc.addPage(page);
            PDPageContentStream contentStream = new PDPageContentStream(doc, page);

            contentStream.beginText();
            contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), fontSize);
            contentStream.setLeading(leading);
            contentStream.newLineAtOffset(margin, yStart);

            float currentY = yStart;
            String[] lines = userText.split("\n");

            for (String line : lines) {
                // Check if we need a new page
                if (currentY - leading < bottomMargin) {
                    // Close current page
                    contentStream.endText();
                    contentStream.close();

                    // Create new page
                    page = new PDPage();
                    doc.addPage(page);
                    contentStream = new PDPageContentStream(doc, page);

                    // Reset position
                    contentStream.beginText();
                    contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), fontSize);
                    contentStream.setLeading(leading);
                    contentStream.newLineAtOffset(margin, yStart);
                    currentY = yStart;
                }

                // Write the line
                contentStream.showText(line);
                contentStream.newLine();
                currentY -= leading;
            }

            contentStream.endText();
            contentStream.close();

            doc.save(outputPath);
            System.out.println("PDF created at: " + outputPath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}