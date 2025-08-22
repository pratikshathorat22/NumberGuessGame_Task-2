package com.guessgame;

import javax.swing.SwingUtilities;

public class NumberGuessGame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GameUI().startGame();
        });
    }
}
