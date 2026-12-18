package com.company.adapters;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class FlashcardExportAdapter {

    public void exportToCSV(List<String[]> flashcards) {
        try (FileWriter writer = new FileWriter("flashcards.csv")) {
            for (String[] flashcard : flashcards) {
                writer.append(String.join(",", flashcard)).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void exportToHTML(List<String[]> flashcards) {
        try (FileWriter writer = new FileWriter("flashcards.html")) {
            writer.append("<html><body>\n");
            for (String[] flashcard : flashcards) {
                writer.append(String.format("<p>%s: %s</p>\n", flashcard[0], flashcard[1]));
            }
            writer.append("</body></html>\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}