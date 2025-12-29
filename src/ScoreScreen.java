package org.cis1200.penngeoguesser;

import javax.swing.*;
import java.awt.*;

public class ScoreScreen {
    JFrame frame;

    public ScoreScreen(double score, GameFlow gameFlow) {
        frame = new JFrame("Score Screen");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        JLabel scoreLabel = new JLabel("Your Score: " + Math.round(score), SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));

        frame.add(scoreLabel, BorderLayout.CENTER);


        JButton continueButton = new JButton("Next Round");
        continueButton.addActionListener(e -> {
            frame.dispose();
            if (gameFlow.getCurrentRound() >= 3) { // change for now
                gameFlow.launchFinalScoreScreen();
            } else {
                gameFlow.launchNextImageScreen();
            }
        });

        frame.add(continueButton, BorderLayout.SOUTH);
        frame.setVisible(true);
    }
}
