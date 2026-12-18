package com.company;

import com.company.adapters.FlashcardExportAdapter;
import java.util.ArrayList;
import java.util.List;

public class MainClass {

    public static void main(String[] args) {
        FlashcardExportAdapter adapter = new FlashcardExportAdapter();
        List<String[]> flashcards = new ArrayList<>();
        flashcards.add(new String[]{"Java", "A programming language"});
        flashcards.add(new String[]{"REST", "Representational state transfer"});
        adapter.exportToCSV(flashcards);
        adapter.exportToHTML(flashcards);
    }
}