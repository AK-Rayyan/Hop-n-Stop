# Hop-n-Stop ⛀⛁

A fully functional two-player Checkers game built with Java and JavaFX, featuring user authentication, a tutorial mode, a countdown timer, sound effects, and a complete UI with multiple scenes.

## Screenshots

### Main Menu
<img width="1389" height="868" alt="menu" src="https://github.com/user-attachments/assets/ebc78b32-8f38-4c2a-88a5-1bcf53b7a722" />
The main menu greets players with the Hop-n-Stop branding and provides navigation to Play, Tutorial, Settings, and Credits.

### Gameplay
<img width="1389" height="868" alt="gameplay" src="https://github.com/user-attachments/assets/04e94512-a891-4e0e-85e9-ff94e2f79672" />
The game board features a full 8x8 checkers board with red and black pieces, a live countdown timer, capture tracker, and quick-access home and settings buttons.

### Tutorial Mode
<img width="1389" height="868" alt="tutorial" src="https://github.com/user-attachments/assets/3945cdf3-81d4-4b9b-8bab-30d407154fdd" />
A step-by-step interactive tutorial walks new players through the rules of checkers with guided instructions displayed below the board.

### Settings
<img width="1389" height="868" alt="settings" src="https://github.com/user-attachments/assets/84eb97a4-ecaf-4140-95e7-e71ca4edc82b" />
The settings panel allows players to toggle sound effects and background music on or off, and access login or sign-up without leaving the screen.

### Sign Up
<img width="1389" height="868" alt="signup" src="https://github.com/user-attachments/assets/061d7756-8596-4575-8a5b-cb3e3ec44588" />
Players can create an account with their name, Gmail, and password to save their profile.

### Login
<img width="1389" height="868" alt="login" src="https://github.com/user-attachments/assets/08d32f6b-56b1-4ace-b96e-1b9821915e11" />
Returning players can log in with their credentials to access their saved profile.

---

## Features

- **Two-player Checkers** — full rule implementation including piece captures and king promotion
- **User Authentication** — login and sign-up system with Gmail validation and persistent user data
- **Countdown Timer** — 10-minute match timer to keep games competitive
- **Capture Tracking** — live scoreboard tracking captured pieces for both players
- **Tutorial Mode** — dedicated interactive tutorial to help new players learn the game
- **Sound Effects & Background Music** — audio feedback for moves, captures, wins, and UI interactions
- **Settings Panel** — in-game settings accessible without leaving the match
- **Multiple Scenes** — intro, login, sign-up, main menu, tutorial, gameplay, and credits screens

## Tech Stack

- **Language:** Java
- **UI Framework:** JavaFX
- **Build Tool:** Gradle

## Getting Started

### Prerequisites

- Java 22
- Gradle 8.8+

### Run the project

```bash
git clone https://github.com/AK-Rayyan/Hop-n-Stop.git
cd Hop-n-Stop
./gradlew run
```

## Project Structure

```
src/main/java/com/example/hopnstop/
├── panes/
│   ├── CheckerBoardPane.java   # Core game board logic
│   ├── PlayPane.java           # Gameplay UI layout
│   ├── TimerPane.java          # Countdown timer component
│   ├── LoginPane.java          # Login form
│   ├── SignUpPane.java         # Registration form
│   ├── SettingsPane.java       # In-game settings
│   ├── TutorialPane.java       # Tutorial board
│   └── EndPane.java            # End game screen
├── scenes/
│   ├── PlayScene.java
│   ├── LoginScene.java
│   ├── SignUpScene.java
│   ├── TutorialScene.java
│   ├── IntroScene.java
│   └── CreditScene.java
├── UserData.java               # User auth and data management
├── Background_Music.java       # Music controller
├── Sound_Effects.java          # SFX handler
├── BlackPiece.java             # Game piece logic
└── Main_Menu.java              # App entry point
```

## What I Learned

- Designing and implementing game logic from scratch in an object-oriented language
- Building multi-scene JavaFX applications with reusable UI components
- Handling user input validation and basic authentication flows
- Managing application state across scenes
- Integrating audio into a desktop application
