package org.cis1200.penngeoguesser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


public class GuessScreen {
    private JFrame frame;
    private int xActual;
    private int yActual;
    private final GameFlow gameFlow;

    public GuessScreen(Point actual, GameFlow gameFlow) {
        xActual = actual.x;
        yActual = actual.y;
        this.gameFlow = gameFlow;

        frame = new JFrame("Guess the location!");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        ImageIcon imageIcon =
                new ImageIcon("assets/pennCampus.jpg");
        Image scaledImage = imageIcon.getImage().getScaledInstance(740, 550, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(scaledImage);
        JLabel label = new JLabel(resizedIcon);
        label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                int finalScore = getScore(x, y, xActual, yActual);
                frame.dispose();
                gameFlow.addGuess(new Point(x, y), new Point(xActual, yActual), finalScore);
                gameFlow.saveGame();
                gameFlow.launchScoreScreen(finalScore);
            }
        });

        frame.setLayout(new BorderLayout());
        frame.add(label, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    public int getScore(int x1, int y1, int x2, int y2) {
        double distance = Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
        double maxDistance = 600.0;

        double penalty = Math.min(distance / maxDistance, 1.0);
        double score = 5000 * (1 - penalty);

        if (score < 0) {
            score = 0;
        }
        System.out.println(score);
        return (int) score;
    }
}
