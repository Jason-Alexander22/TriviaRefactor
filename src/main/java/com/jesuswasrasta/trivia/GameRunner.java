package com.jesuswasrasta.trivia;

import java.util.Random;

public class GameRunner {
    public static void main(String[] args) {
        Game aGame = new Game();
        aGame.add("Chet");
        aGame.add("Pat");
        aGame.add("Sue");

        Random rand = new Random();
        boolean isGameRunning;

        do {
            aGame.roll(rand.nextInt(5) + 1);

            if (rand.nextInt(9) == 7) {
                isGameRunning = aGame.wrongAnswer();
            } else {
                isGameRunning = aGame.wasCorrectlyAnswered();
            }
        } while (isGameRunning);
    }
}