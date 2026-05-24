package com.jesuswasrasta.trivia;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class QuestionDeck {
    // Refactor Switch Statement: Menggunakan Map agar dinamis dan sesuai prinsip OCP
    private Map<String, LinkedList<String>> questionsByCategory = new HashMap<>();
    private final String[] categories = {"Pop", "Science", "Sports", "Rock"};

    public QuestionDeck() {
        for (String category : categories) {
            questionsByCategory.put(category, new LinkedList<>());
        }
        
        for (int i = 0; i < 50; i++) {
            for (String category : categories) {
                // Sesuai dengan materi PPT, string digabung secara iteratif
                questionsByCategory.get(category).addLast(category + " Question " + i);
            }
        }
    }

    public String getCategory(int place) {
        return categories[place % categories.length];
    }

    public String drawQuestion(int place) {
        String category = getCategory(place);
        return questionsByCategory.get(category).removeFirst();
    }
}