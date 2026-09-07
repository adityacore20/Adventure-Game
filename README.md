# 2D Adventure Game

Welcome to my 2D tile-based adventure game! I built this using Java (Swing/AWT). It's a fun, retro-style game where you explore the map, collect items, and try to find the hidden treasure.

## How to Play

Your main goal is to navigate the world and find the treasure chest to win. But it's not that simple—your path is blocked by locked doors! You'll need to explore to find keys, and maybe pick up a speed boost along the way.

### Controls

Move your character using either standard gaming keys or Vim keys (if that's your thing!):
*   **Up**: `W` or `K`
*   **Down**: `S` or `J`
*   **Left**: `A` or `H`
*   **Right**: `D` or `L`

### Items in the Game

*   **Key**: Grab these to unlock doors.
*   **Door**: Blocks your path. You need 1 Key to open 1 Door.
*   **Boots**: Pick these up to run faster!
*   **Treasure Chest**: Reach the chest to finish and win the game.

## How to Run the Game

You just need Java installed on your computer to play this.

**Using an IDE (VS Code, Eclipse, IntelliJ, etc.):**
1. Open the folder in your IDE.
2. Find `src/main/Main.java`.
3. Hit the Run button!

**Using the Terminal / Command Line:**
We've included a simple script to make running the game from the terminal incredibly easy.

For Mac and Linux users, simply open your terminal in the root folder of the project and run:

```bash
./run.sh
```

*(This script automatically compiles the Java files and runs the game while correctly including the `resources` folder in the classpath!)*

For Windows users, you can compile and run using these commands:
```cmd
mkdir bin
javac -d bin src/main/*.java src/entity/*.java src/Objects/*.java src/tile/*.java
java -cp "bin;src" main.Main
```


