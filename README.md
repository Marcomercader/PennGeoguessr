# Penn GeoGuessr

A GeoGuessr-style geography game for the University of Pennsylvania campus, built in Java Swing. Players are shown a photo taken somewhere on Penn's campus, then guess where it was taken by clicking on a campus map. The closer the guess, the higher the score.

<p align="center">
  <img src="screenshots/02-image-screen.png" alt="A round in progress — memorize the location before the timer runs out" width="600">
</p>

## Gameplay

Each game is 3 rounds:

1. A campus photo appears for a few seconds (how long depends on difficulty).
2. When time runs out, the photo disappears and the campus map appears.
3. Click the map where you think the photo was taken — scoring is distance-based, up to 5,000 points per round.

| Difficulty | Viewing time | Image |
|------------|--------------|-------|
| Easy       | 15 seconds   | Full color |
| Medium     | 10 seconds   | Full color |
| Hard       | 5 seconds    | Black & white |

## Screenshots

| Start screen | Guess on the map |
|---|---|
| ![Start screen](screenshots/01-start-screen.png) | ![Guess screen](screenshots/04-guess-screen.png) |

| Hard mode (black & white) | Round score | Final score |
|---|---|---|
| ![Hard mode](screenshots/03-image-screen-hard.png) | ![Score screen](screenshots/05-score-screen.png) | ![Final score](screenshots/06-final-score-screen.png) |

## Features

- Image-based guessing game using real Penn campus photos
- Distance-based scoring system (up to 5,000 points per round)
- Three difficulty modes that change viewing time and image processing
- Hard mode converts photos to black & white via 2D pixel-array processing
- High score tracking across game sessions
- Save mid-game and resume later ("Continue prev" on the start screen)

## How to Run

**Requirements:** Java 11+ and [Git LFS](https://git-lfs.com) (the campus photos are stored with LFS).

```bash
git lfs install
git clone https://github.com/Marcomercader/PennGeoguessr.git
cd PennGeoguessr
./run.sh
```

Or compile and run manually:

```bash
javac -d out $(find src -name '*.java' ! -name 'TestEverything.java')
java -cp out org.cis1200.Game
```

Run from the repository root — the game loads images from the relative `assets/` folder.

## Tech Stack

- Java
- Java Swing / AWT for the graphical user interface
- Object-oriented programming principles

## Technical Highlights

- Used Java Collections (`List`, `Map`) to manage dynamic game state, user guesses, and image selection
- Implemented file I/O to save and restore full mid-game state, allowing players to quit and later resume gameplay
- Processed images using 2D pixel arrays to apply grayscale transformations in hard difficulty mode
- Separated core game logic from GUI components to improve testability and maintainability
- Wrote unit tests to validate core game logic independently of the user interface (`TestEverything.java`, requires JUnit)

## Project Structure

- `Game` — entry point for the application
- `GameFlow` — central controller managing game state and screen transitions
- `StartScreen`, `ImageScreen`, `GuessScreen`, `ScoreScreen`, `FinalScoreScreen` — UI rendering and user interaction for each phase of the game
- `Guess`, `HighScore` — data classes encapsulating game data and scoring logic
