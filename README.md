# 2048 (Java Console Version)

A simple **console-based implementation of the classic 2048 game** written in Java.  
The game runs entirely in the terminal and allows the player to move tiles using text commands.

The goal is to combine tiles with the same number to create larger values while preventing the board from filling up.

---

## How the Game Works

- The game uses a **4×4 grid**.
- Each turn, a **2 tile spawns randomly** on the board.
- The player enters a move (`up`, `down`, `left`, `right`).
- Tiles slide in the chosen direction.
- **Matching tiles merge** into a tile with double the value.
- The game ends when **the board is full and no more moves are possible**.

Example board:

```bash
[0002][0004][----][----]
[0002][----][----][----]
[----][----][----][----]
[----][----][----][----]
```



`----` represents an empty space.

---

## Controls

You can enter either the full word or the first letter.

| Command | Action |
|------|------|
| `up` or `u` | Move tiles up |
| `down` or `d` | Move tiles down |
| `left` or `l` | Move tiles left |
| `right` or `r` | Move tiles right |

Example:

```Enter your move: left```

---

## Project Structure
```bash
├── GameRunner.java # Main game loop and user input handling
├── Board.java # Game board logic and tile movement
└── util/
    └── Color.java # Console color utility (optional visual enhancement)
```


### `GameRunner`
Handles:
- Starting the game
- Reading player input
- Running the main game loop
- Detecting when the player loses
- Restarting the game

### `Board`
Handles:
- Creating and storing the board
- Spawning random tiles
- Moving tiles in each direction
- Merging tiles
- Detecting loss conditions
- Calculating the final score
- Printing the board in a formatted way

---

## How to Run

### 1. Clone the repository

```bash
git clone https://github.com/brianstearns/2048
cd 2048
```

### 2. Compile

```javac GameRunner.java```

### 3. Run

```java GameRunner```

## Features

- Console-based UI
- Random tile spawning
- Tile merging mechanics
- Score calculation
- Restart option after losing
- Clean board formatting
- Optional colored console output

## Future Improvements

### Some possible improvements:

- Add proper 2048 win detection
- Improve loss detection (check for possible merges)
- Add score tracking during gameplay
- Add color-coded tiles
- Implement arrow key input
- Create a GUI version (JavaFX or Swing)


### Created as a Java programming project to practice:

- Object-Oriented Programming
- 2D arrays
- Game logic
- User input handling