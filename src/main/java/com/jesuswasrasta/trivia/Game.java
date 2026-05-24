package com.jesuswasrasta.trivia;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private List<Player> players = new ArrayList<>();
    private QuestionDeck deck = new QuestionDeck();
    private int currentPlayerIndex = 0;
    private boolean isGettingOutOfPenaltyBox;

    public boolean isPlayable() {
        return (players.size() >= 2);
    }

    public boolean add(String playerName) {
        players.add(new Player(playerName));
        System.out.println(playerName + " was added");
        System.out.println("They are player number " + players.size());
        return true;
    }

    public int howManyPlayers() {
        return players.size();
    }

    public void roll(int roll) {
        Player current = getCurrentPlayer();
        System.out.println(current.getName() + " is the current player");
        System.out.println("They have rolled a " + roll);

        if (current.isInPenaltyBox()) {
            if (roll % 2 != 0) {
                isGettingOutOfPenaltyBox = true;
                System.out.println(current.getName() + " is getting out of the penalty box");
                executeMove(current, roll);
            } else {
                // Teks status disesuaikan dengan Slide PPT ke-10
                System.out.println(current.getName() + " stays in the penalty box"); 
                isGettingOutOfPenaltyBox = false;
            }
        } else {
            executeMove(current, roll);
        }
    }

    // Refactor Duplicate Code: Logika posisi diekstrak ke dalam method ini
    private void executeMove(Player player, int roll) {
        player.move(roll);
        System.out.println(player.getName() + "'s new location is " + player.getPlace());
        System.out.println("The category is " + deck.getCategory(player.getPlace()));
        System.out.println(deck.drawQuestion(player.getPlace()));
    }

    public boolean wasCorrectlyAnswered() {
        Player current = getCurrentPlayer();
        
        if (current.isInPenaltyBox() && !isGettingOutOfPenaltyBox) {
            return nextTurn(true); 
        }

        System.out.println("Answer was correct!!!!");
        
        // Refactor Feature Envy: Game tinggal memanggil method ini dari Player tanpa perlu tahu data internalnya
        System.out.println(current.addCoinAndGetStatus());
        
        return nextTurn(!current.hasWon()); 
    }

    public boolean wrongAnswer() {
        Player current = getCurrentPlayer();
        System.out.println("Question was incorrectly answered");
        System.out.println(current.getName() + " was sent to the penalty box");
        current.setInPenaltyBox(true);
        
        return nextTurn(true); 
    }

    private boolean nextTurn(boolean continueGame) {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        return continueGame; 
    }

    private Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }
}