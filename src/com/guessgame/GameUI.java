package com.guessgame;

import javax.swing.*;
import java.util.Random;

public class GameUI {
    private int randomNumber;
    private int attempts;
    private int totalScore;
    private int rounds;
    private int maxRounds = 3;
    private int maxAttempts = 5;

    private Random rand = new Random();

    public void startGame() {
        totalScore = 0;
        rounds = 0;

        while (rounds < maxRounds) {
            randomNumber = rand.nextInt(100) + 1;
            attempts = 0;
            rounds++;

            JOptionPane.showMessageDialog(null, "Round " + rounds + " starts! Guess a number between 1 and 100");

            boolean guessed = false;
            while (attempts < maxAttempts && !guessed) {
                String input = JOptionPane.showInputDialog(null, "Enter your guess:");
                if (input == null) { // Cancel pressed
                    JOptionPane.showMessageDialog(null, "Game cancelled!");
                    return;
                }

                try {
                    int guess = Integer.parseInt(input);
                    attempts++;

                    if (guess < randomNumber) {
                        JOptionPane.showMessageDialog(null, "Too low! Attempts: " + attempts);
                    } else if (guess > randomNumber) {
                        JOptionPane.showMessageDialog(null, "Too high! Attempts: " + attempts);
                    } else {
                        guessed = true;
                        int score = maxAttempts - attempts + 1;
                        totalScore += score;
                        JOptionPane.showMessageDialog(null, "Correct! You guessed in " + attempts + " attempts.\nPoints earned: " + score);
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Enter a valid number!");
                }
            }

            if (!guessed) {
                JOptionPane.showMessageDialog(null, "Out of attempts! The number was: " + randomNumber);
            }
        }

        JOptionPane.showMessageDialog(null, "Game over! Total score: " + totalScore);
    }
}
