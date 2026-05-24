package com.jesuswasrasta.trivia;

public class Player {
    private String name;
    private int place = 0;
    private int goldCoins = 0;
    private boolean inPenaltyBox = false;

    public Player(String name) {
        this.name = name;
    }

    public void move(int roll) {
        this.place = (this.place + roll) % 12;
    }

    // Refactor Feature Envy: Logika penambahan koin dan teks status ada di dalam Player
    public String addCoinAndGetStatus() {
        this.goldCoins++;
        return this.name + " now has " + this.goldCoins + " coins.";
    }

    public boolean hasWon() {
        return goldCoins == 6;
    }

    // Getters & Setters
    public String getName() { return name; }
    public int getPlace() { return place; }
    public int getGoldCoins() { return goldCoins; }
    public boolean isInPenaltyBox() { return inPenaltyBox; }
    public void setInPenaltyBox(boolean inPenaltyBox) { this.inPenaltyBox = inPenaltyBox; }
}