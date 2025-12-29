package org.cis1200.penngeoguesser;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FinalScoreScreen {
    JFrame frame;

    public FinalScoreScreen(List<Guess> guesses, double totalScore, List<Double> topScores,
                            GameFlow gameFlow) {
        frame = new JFrame("Final Score");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.setLayout(new BorderLayout());

        JPanel guessPanel = new JPanel();
        guessPanel.setLayout(new BoxLayout(guessPanel, BoxLayout.Y_AXIS));

        int round = 1;
        for (Guess g : guesses) {
            JLabel roundLabel = new JLabel("Round " + round + ": " + Math.round(g.getScore()) +
                    " points");
            guessPanel.add(roundLabel);
            round++;
        }

        JLabel totalLabel = new JLabel("Total Score: " + Math.round(totalScore),
                SwingConstants.CENTER);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel highScorePanel = new JPanel();
        highScorePanel.setLayout(new BoxLayout(highScorePanel, BoxLayout.Y_AXIS));

        JLabel highScoreTitle = new JLabel("Top 3 High Scores:");
        highScoreTitle.setFont(new Font("Arial", Font.BOLD, 18));
        highScorePanel.add(highScoreTitle);

        int place = 1;
        for (double score : topScores) {
            JLabel scoreLabel = new JLabel(place + ". " + Math.round(score));
            highScorePanel.add(scoreLabel);
            place++;
        }

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout());
        centerPanel.add(new JScrollPane(guessPanel), BorderLayout.CENTER);
        centerPanel.add(highScorePanel, BorderLayout.EAST);

        frame.add(totalLabel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);

        JButton restartButton = new JButton("Play Again");
        restartButton.addActionListener(e -> {
            frame.dispose();
            gameFlow.launchStartScreen();
        });

        frame.add(restartButton, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
