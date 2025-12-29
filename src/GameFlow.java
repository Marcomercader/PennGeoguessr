package org.cis1200.penngeoguesser;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GameFlow {
    private StartScreen start;
    private List<Guess> guesses = new ArrayList<>();
    private HighScore highScore = new HighScore();
    private double totalScore = 0;

    public void launchStartScreen() {
        start = new StartScreen(this, highScore);
    }

    public void startGame() {
        new ImageScreen(start.getDifficulty(), this);
    }

    public static void main(String[] args) {
        GameFlow flow = new GameFlow();
        flow.launchStartScreen();
    }

    public void launchGuessScreen(Point location) {
        new GuessScreen(location, this);
    }

    public void launchScoreScreen(int score) {
        new ScoreScreen(score, this);
    }

    public void addGuess(Point userGuess, Point correctAnswer, double score) {
        guesses.add(new Guess(userGuess, correctAnswer, score));
        totalScore += score;
    }

    public int getCurrentRound() {
        return guesses.size();
    }

    public void launchFinalScoreScreen() {
        highScore.update(totalScore);
        new FinalScoreScreen(guesses, totalScore, highScore.getTopScores(), this);

        File saveFile = new File("savedgame.txt");
        if (saveFile.exists()) {
            saveFile.delete();
        }
    }

    public void launchNextImageScreen() {
        new ImageScreen(start.getDifficulty(), this);
    }

    public void saveGame() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("savedgame.txt"))) {
            writer.println(totalScore);
            writer.println(start.getDifficulty());
            for (Guess guess : guesses) {
                writer.println(guess.getUserGuess().x + "," + guess.getUserGuess().y + ","
                        + guess.getCorrectAnswer().x + "," + guess.getCorrectAnswer().y + ","
                        + guess.getScore());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadGame() {
        File saveFile = new File("savedgame.txt");
        if (!saveFile.exists()) {
            JOptionPane.showMessageDialog(null, "No saved game found! Starting new game!",
                    "Error", JOptionPane.ERROR_MESSAGE);
            launchStartScreen();
            return;
        }
        try (Scanner scanner = new Scanner(new File("savedgame.txt"))) {
            if (scanner.hasNextLine()) {
                totalScore = Double.parseDouble(scanner.nextLine());
            }
            if (scanner.hasNextLine()) {
                int savedDifficulty = Integer.parseInt(scanner.nextLine());
                start.setDifficulty(savedDifficulty);
            }
            guesses.clear();
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                Point userGuess = new Point(Integer.parseInt(parts[0]),
                        Integer.parseInt(parts[1]));
                Point correctAnswer = new Point(Integer.parseInt(parts[2]),
                        Integer.parseInt(parts[3]));
                double score = Double.parseDouble(parts[4]);
                guesses.add(new Guess(userGuess, correctAnswer, score));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void resetGame() {
        guesses.clear();
        totalScore = 0;
    }

}

