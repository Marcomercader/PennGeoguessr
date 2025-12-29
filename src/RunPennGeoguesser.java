package org.cis1200.penngeoguesser;

public class RunPennGeoguesser implements Runnable {
    public void run() {
        GameFlow gameFlow = new GameFlow();
        gameFlow.launchStartScreen();
    }
}
