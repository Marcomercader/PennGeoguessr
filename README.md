# Penn GeoGuessr

## Overview
Penn GeoGuessr is a Java-based geography game inspired by GeoGuessr. Players are shown images taken around the University of Pennsylvania campus and must guess the corresponding location on a campus map. Scores are calculated based on how close the player’s guess is to the correct location.

## Features
- Image-based guessing game using real Penn campus locations  
- Multiple game screens including start, image preview, guessing, score, and final score views  
- Distance-based scoring system  
- Difficulty modes (Easy, Medium, Hard) that affect gameplay  
- High score tracking across game sessions  
- Ability to save and resume a game mid-session  

## Tech Stack
- Java  
- Java Swing / AWT for the graphical user interface  
- Object-oriented programming principles  

## Technical Highlights
- Used Java Collections (`List`, `Map`) to manage dynamic game state, user guesses, and image selection  
- Implemented file I/O to save and restore full mid-game state, allowing players to quit and later resume gameplay  
- Processed images using 2D pixel arrays to apply grayscale transformations in hard difficulty mode  
- Separated core game logic from GUI components to improve testability and maintainability  
- Wrote unit tests to validate core game logic independently of the user interface  

## Gameplay
- Players are shown an image from the Penn campus for a limited time  
- After the image disappears, players click on a campus map to make a guess  
- Scores are computed based on distance from the correct location  
- Difficulty modes change image visibility and processing behavior  

## Project Structure
- `RunPennGeoguesser` serves as the entry point for the application  
- `GameFlow` acts as the central controller, managing game state and screen transitions  
- Individual screen classes (`StartScreen`, `ImageScreen`, `GuessScreen`, `ScoreScreen`, `FinalScoreScreen`) handle UI rendering and user interaction  
- Data classes (`Guess`, `HighScore`) encapsulate game data and scoring logic  

## How to Run

This project uses Git LFS for image assets. After cloning the repository, make sure Git LFS is initialized and the assets are pulled. The main entry point for the application is `Game.java`.


```bash
git lfs install
git lfs pull

