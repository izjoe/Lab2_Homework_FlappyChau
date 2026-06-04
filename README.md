# Lab2_Homework_FlappyChau

## Overview

This repository contains the Lab 2 homework project.  
The project is a Flappy Bird-style Android game with two gameplay modes:

- Manual mode: the player controls the bird by tapping the screen.
- AI mode: the bird is controlled automatically using an AI decision logic.

The project also includes Python files for training, testing, and exporting the AI model used in the game.

---

## Features

- Flappy Bird-style gameplay
- Manual play mode
- AI auto-play mode
- Menu screen with mode selection
- Bird movement and gravity
- Pipe obstacle generation
- Collision detection
- Score tracking
- Game over state
- Sound effects
- AI decision logic for automatic jumping
- Python scripts for AI training and testing

---

## Tech Stack

- Kotlin
- Android Studio
- Gradle Kotlin DSL
- Android Custom View
- Canvas Drawing
- Python
- AI model training script
- Pickle model file

---

## Project Structure

```text
Lab2_Homework_FlappyChau/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/flappynhan/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── GameActivity.kt
│   │   │   │   └── ui/
│   │   │   │       └── GameView.kt
│   │   │   ├── python/
│   │   │   ├── res/
│   │   │   └── AndroidManifest.xml
│   └── build.gradle.kts
│
├── results/
├── export_model.py
├── game.py
├── test_ai.py
├── train.py
├── winner.pkl
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
└── README.md
```

---

## Main Components

### MainActivity.kt

`MainActivity.kt` is the main menu screen of the application.  
It contains two buttons:

- Manual mode button
- AI mode button

When the user selects a mode, the app opens `GameActivity` and passes the selected mode through an Intent.

---

### GameActivity.kt

`GameActivity.kt` receives the selected mode and starts the game screen.  
It creates a `GameView` object and passes the `isAi` value to decide whether the game runs in manual mode or AI mode.

---

### GameView.kt

`GameView.kt` contains the main gameplay logic, including:

- Drawing the background
- Drawing the bird
- Drawing pipes
- Updating bird physics
- Moving obstacles
- Checking collision
- Playing sound effects
- Showing score
- Handling game over
- Restarting the game
- Running AI auto-play logic

In manual mode, the user taps the screen to make the bird jump.  
In AI mode, the bird automatically decides when to jump based on the bird position and pipe position.

---

### Python AI Files

The repository also includes Python files related to AI development:

- `train.py`: used to train the AI model
- `test_ai.py`: used to test the trained AI
- `export_model.py`: used to export model parameters
- `game.py`: Python version or simulation of the game logic
- `winner.pkl`: saved trained model file

---

## How to Run

### Requirements

Before running the Android app, make sure you have installed:

- Android Studio
- Android SDK
- JDK 17 or higher
- Android Emulator or a real Android device

For the Python AI part, make sure you have:

- Python 3.9 or higher
- pip

---

### Run Android App with Android Studio

1. Clone this repository:

```bash
git clone https://github.com/izjoe/Lab2_Homework_FlappyChau.git
```

2. Open **Android Studio**.

3. Choose **Open an Existing Project**.

4. Select the cloned project folder:

```text
Lab2_Homework_FlappyChau
```

5. Wait for Gradle to sync.

6. Select an Android emulator or connect a real Android device.

7. Click the **Run** button.

8. The app will launch and show the mode selection screen.

---

### Run Android App with Terminal

For macOS or Linux:

```bash
./gradlew build
```

For Windows:

```bash
gradlew.bat build
```

To install the debug version on a connected Android device:

```bash
./gradlew installDebug
```

---

### Run Python AI Scripts

Create and activate a virtual environment:

```bash
python3 -m venv .venv
source .venv/bin/activate
```

For Windows:

```bash
python -m venv .venv
.venv\Scripts\activate
```

Install required libraries if needed:

```bash
pip install pygame neat-python
```

Run the training script:

```bash
python train.py
```

Run the AI testing script:

```bash
python test_ai.py
```

Export model parameters:

```bash
python export_model.py
```

---

## How to Play

### Manual Mode

1. Select **Manual Mode**.
2. Tap the screen to make the bird jump.
3. Avoid hitting pipes.
4. Try to get the highest score possible.

### AI Mode

1. Select **AI Mode**.
2. The bird will automatically decide when to jump.
3. Watch how the AI plays the game without manual control.

---

## Notes

- This is the Lab 2 homework version.
- Unlike the in-class version, this version includes AI auto-play.
- The Android game contains both manual and AI modes.
- Python files are included for AI training, testing, and model export.

---

## Future Improvements

- Improve AI performance
- Add more training generations
- Add high score history
- Add better game menu UI
- Add pause and resume function
- Add difficulty levels
- Store AI model configuration more clearly
- Improve animation and visual effects

---

## Author

**Nguyễn Bảo Châu**

- University: University of Information Technology – VNUHCM
- Major: Information System
- Email: baochaune21@gmail.com

---

## License

This project is used for educational purposes.
