package org.cis1200.penngeoguesser;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HighScore {
    private List<Double> topScores;

    public HighScore() {
        this.topScores = new ArrayList<>();
    }

    public void update(double newScore) {
        topScores.add(newScore);
        Collections.sort(topScores, Collections.reverseOrder());
        if (topScores.size() > 3) {
            topScores = new ArrayList<>(topScores.subList(0, 3));
        }
    }

    public List<Double> getTopScores() {
        return new ArrayList<>(topScores);
    }
}
