package org.cis1200.penngeoguesser;

import java.awt.*;
import java.util.List;

public class TestEverything {
    public static void main(String[] args) {
        testGameFlow();
        testSavingLoading();
        testHighScore();
        testGuess();
        testImageScreen();
        testGuessScreen();
        testEmptyHighScore();
        testExtremeDistanceScoring();
        testInvalidFilenameParsing();
        System.out.println("All basic tests executed.");
    }

    public static void testGameFlow() {
        System.out.println("Testing GameFlow launch...");
        try {
            GameFlow flow = new GameFlow();
            flow.launchStartScreen();
            System.out.println("GameFlow launch passed.");
        } catch (Exception e) {
            assert false : "GameFlow initialization failed with exception: " + e.getMessage();
        }
    }

    public static void testSavingLoading() {
        System.out.println("Testing Save/Load functionality...");
        GameFlow flow = new GameFlow();
        flow.addGuess(new Point(100, 100), new Point(110, 110), 4500);
        flow.launchStartScreen();
        flow.saveGame();
        flow.loadGame();
        assert flow.getCurrentRound() == 1 : "Should have 1 guess after loading";
        System.out.println("Saving and Loading passed.");
    }

    public static void testHighScore() {
        System.out.println("Testing HighScore updating...");
        HighScore hs = new HighScore();
        hs.update(5000);
        hs.update(6000);
        hs.update(4000);
        hs.update(7000);
        List<Double> topScores = hs.getTopScores();
        assert topScores.size() == 3 : "Should have only 3 high scores";
        assert topScores.get(0) >= topScores.get(1) : "Scores should be sorted";
        System.out.println("HighScore updating passed.");
    }

    public static void testGuess() {
        System.out.println("Testing Guessing...");
        Guess guess = new Guess(new Point(10, 10), new Point(20, 20), 4800);
        assert guess.getUserGuess().equals(new Point(10, 10)) : "User guess mismatch";
        assert guess.getCorrectAnswer().equals(new Point(20, 20)) : "Correct answer mismatch";
        assert guess.getScore() == 4800 : "Score mismatch";
        System.out.println("Guessing passed.");
    }

    public static void testImageScreen() {
        System.out.println("Testing ImageScreen coordinate parsing...");
        GameFlow dummyFlow = new GameFlow();
        ImageScreen screen = new ImageScreen(1, dummyFlow);
        Point p = screen.parseCoordinates("src/images/432-230.png");
        assert p.x == 432 && p.y == 230 : "Parsed coordinates mismatch";
        System.out.println("ImageScreen parsing passed.");
    }

    public static void testGuessScreen() {
        System.out.println("Testing GuessScreen scoring...");
        GuessScreen gs = new GuessScreen(new Point(100, 100), new GameFlow());
        int score = gs.getScore(100, 100, 110, 110);
        assert score <= 5000 && score >= 0 : "Score should be between 0 and 5000";
        System.out.println("GuessScreen scoring passed.");
    }

    public static void testEmptyHighScore() {
        System.out.println("Testing empty HighScore...");
        HighScore hs = new HighScore();
        List<Double> scores = hs.getTopScores();
        assert scores.isEmpty() : "High scores should be empty initially.";
        System.out.println("Empty HighScore passed.");
    }

    public static void testExtremeDistanceScoring() {
        System.out.println("Testing extreme scoring...");
        GuessScreen gs = new GuessScreen(new Point(0, 0), new GameFlow());
        int score = gs.getScore(0, 0, 1000, 1000);
        assert score == 0 : "Extremely far guess should have zero score.";
        System.out.println("Extreme distance scoring passed.");
    }

    public static void testInvalidFilenameParsing() {
        System.out.println("Testing invalid filename parsing...");
        try {
            GameFlow dummyFlow = new GameFlow();
            ImageScreen screen = new ImageScreen(1, dummyFlow);
            screen.parseCoordinates("src/images/invalidName.png"); // Missing "-"
            System.out.println("Invalid filename parsing failed (should throw).");
        } catch (Exception e) {
            System.out.println("Invalid filename parsing correctly threw exception.");
        }
    }
}

