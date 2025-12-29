package org.cis1200.penngeoguesser;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class ImageScreen {
    private int difficulty;
    private JFrame frame;
    private JLabel image, timeLabel;
    private JPanel panel;
    Timer timer;
    private int time;
    private GameFlow gameFlow;
    private String randomPath;

    private static final List<String> IMAGE_PATHS = List.of(
            "assets/45-226.png",
            "assets/50-151.png",
            "assets/111-192.png",
            "assets/111-228.png",
            "assets/122-221.png",
            "assets/228-192.png",
            "assets/247-233.png",
            "assets/303-218.png",
            "assets/324-230.png",
            "assets/330-226.png",
            "assets/382-211.png",
            "assets/383-223.png",
            "assets/385-228.png",
            "assets/404-218.png",
            "assets/407-231.png",
            "assets/421-230.png",
            "assets/432-230.png",
            "assets/449-175.png",
            "assets/452-182.png",
            "assets/465-170.png",
            "assets/521-237.png",
            "assets/580-228.png",
            "assets/608-164.png",
            "assets/630-213.png",
            "assets/639-234.png",
            "assets/665-224.png",
            "assets/771-224.png",
            "assets/795-220.png",
            "assets/802-193.png",
            "assets/812-179.png",
            "assets/823-196.png",
            "assets/850-211.png",
            "assets/890-229.png",
            "assets/895-224.png",
            "assets/926-231.png",
            "assets/928-221.png"
    );

    public ImageScreen(int selectedDifficulty, GameFlow gameFlow) {
        difficulty = selectedDifficulty;
        this.gameFlow = gameFlow;
        setTime((difficulty + 1) * 5); // change currently

        frame = new JFrame("Penn Geoguessr");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // timer
        timeLabel = new JLabel("Time left " + getTime());
        timeLabel.setFont(new Font("Arial", Font.BOLD, 24));

        panel = new JPanel();

        // image
        Random random = new Random();
        String randomPath = IMAGE_PATHS.get(random.nextInt(IMAGE_PATHS.size()));
        this.randomPath = randomPath;


        JLabel label;
        if (difficulty == 0) {
            label = new JLabel(new ImageIcon(makeBlackAndWhite(randomPath)));
        } else {
            ImageIcon imageIcon = new ImageIcon(randomPath);
            Image scaledImage = imageIcon.getImage().getScaledInstance(800, 800,
                    Image.SCALE_SMOOTH);
            ImageIcon resizedIcon = new ImageIcon(scaledImage);
            label = new JLabel(resizedIcon);
        }

        panel.add(timeLabel);
        panel.add(label);

        frame.add(panel, BorderLayout.CENTER);

        frame.setSize(800, 1200);
        frame.setVisible(true);

        timer = new Timer();

        TimerTask timerTask = new TimerTask() {
            int count = ((difficulty + 1) * 5) + 1;
            @Override
            public void run() {
                count--;
                setTime(count);
                timeLabel.setText("Time left " + getTime());
                frame.repaint();
                if (count == 0) {
                    timer.cancel();
                    frame.dispose();
                    gameFlow.launchGuessScreen(parseCoordinates(randomPath));
                }
            }
        };
        timer.scheduleAtFixedRate(timerTask, 0, 1000);
    }


    private void setTime(int timer) {
        this.time = timer;
    }

    private int getTime() {
        return this.time;
    }

    public Point parseCoordinates(String path) {
        String filename = path.substring(path.lastIndexOf("/") + 1, path.lastIndexOf("."));

        String[] parts = filename.split("-");

        int x = Integer.parseInt(parts[0]);
        int y = Integer.parseInt(parts[1]);

        return new Point(x, y);
    }

    private Image makeBlackAndWhite(String path) {
        try {
            BufferedImage img = ImageIO.read(new File(path));
            int width = img.getWidth();
            int height = img.getHeight();
            int[][] pixelData = new int[height][width];

            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    int rgb = img.getRGB(x, y);

                    int r = (rgb >> 16) & 0xFF;
                    int g = (rgb >> 8) & 0xFF;
                    int b = rgb & 0xFF;

                    int gray = (r + g + b) / 3;

                    int grayRGB = (0xFF << 24) | (gray << 16) | (gray << 8) | gray;
                    img.setRGB(x, y, grayRGB);

                    pixelData[y][x] = grayRGB; // Save to 2D array
                }
            }

            return img.getScaledInstance(800, 800, Image.SCALE_SMOOTH);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
