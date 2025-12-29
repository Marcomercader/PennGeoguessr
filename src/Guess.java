package org.cis1200.penngeoguesser;

import java.awt.*;

public class Guess {
    private Point userGuess;
    private Point correctAnswer;
    private double score;

    public Guess(Point userGuess, Point correctAnswer, double score) {
        this.userGuess = userGuess;
        this.correctAnswer = correctAnswer;
        this.score = score;
    }

    public double getScore() {
        return score;
    }

    public Point getUserGuess() {
        return userGuess;
    }

    public Point getCorrectAnswer() {
        return correctAnswer;
    }
}
