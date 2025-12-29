package org.cis1200.penngeoguesser;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.List;

public class StartScreen {
    private int difficulty = 1;
    private GameFlow gameFlow;
    private JButton playButton;
    private HighScore highScore;

    private JFrame f;
    private JPanel p1, p2, p3;
    private JLabel l0, l1, l2, l3, l4;
    private JButton b1, b2, b3, b4;

    public int getDifficulty() {
        return difficulty;
    }

    public StartScreen(GameFlow flow, HighScore highScore) {
        this.gameFlow = flow;
        this.highScore = highScore;

        f = new JFrame("Penn Geoguessr");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        l0 = new JLabel("Highscores:");

        List<Double> topScores = highScore.getTopScores();

        l1 = new JLabel(topScores.size() > 0 ? Math.round(topScores.get(0)) + "" : "None");
        l2 = new JLabel(topScores.size() > 1 ? Math.round(topScores.get(1)) + "" : "None");
        l3 = new JLabel(topScores.size() > 2 ? Math.round(topScores.get(2)) + "" : "None");

        l4 = new JLabel("Difficulty");

        b1 = new JButton("Easy");
        b1.addActionListener(e -> {
            difficulty = 2;
        });

        b2 = new JButton("Medium");
        b2.addActionListener(e -> {
            difficulty = 1;
        });

        b3 = new JButton("Hard");
        b3.addActionListener(e -> {
            difficulty = 0;
        });

        b4 = new JButton("Play");
        b4.addActionListener(e -> {
            f.dispose();
            gameFlow.resetGame();
            gameFlow.startGame();
        });

        JButton b5 = new JButton("Continue prev");
        b5.setPreferredSize(new Dimension(150, 30));
        b5.addActionListener(e -> {
            f.dispose();
            gameFlow.loadGame();
            gameFlow.startGame();
        });

        p1 = new JPanel();
        p1.setBounds(0, 100, 100, 300);

        p2 = new JPanel();
        p2.setLayout(new BoxLayout(p2, BoxLayout.Y_AXIS));
        p2.setBounds(175, 125, 200, 300);

        p3 = new JPanel();
        p3.setLayout(null);
        b4.setBounds(100, 50, 100, 40);
        p3.add(b4);

        p1.add(l4);
        p1.add(b1);
        p1.add(b2);
        p1.add(b3);

        File saveFile = new File("savedgame.txt");
        if (saveFile.exists()) {
            p1.add(b5);
        }

        JButton instructionsButton = new JButton("Instructions");
        instructionsButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(f,
                    "Welcome to Penn GeoGuessr!\n\n" +
                            "You will be shown 3 images from the Penn campus.\n" +
                            "Each image will be visible for a few seconds depending on " +
                            "difficulty.\n" +
                            "On hard mode, images are converted to black-and-white to make " +
                            "guessing even tougher!\n" +
                            "Afterward, you'll guess the location on the map by clicking \n" +
                            "High scores are automatically recorded and displayed on the start" +
                            " screen.\n" +
                            "You can also save your game midway and continue later without" +
                            " losing progress!" +
                            "\n\n" +
                            "Closer guesses score more points!\n" +
                            "Good luck!",
                    "Instructions",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        p2.add(l0);
        p2.add(l1);
        p2.add(l2);
        p2.add(l3);
        p2.add(Box.createRigidArea(new Dimension(0, 20))); // space before instructions
        p2.add(instructionsButton);

        p3.add(b4);

        p1.setBackground(Color.white);
        p2.setBackground(Color.white);
        p3.setBackground(Color.white);

        f.add(p1);
        f.add(p2);
        f.add(p3);

        f.setSize(300, 300);
        f.setVisible(true);
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }
}
