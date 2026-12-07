# Breakout

A Java implementation of Arkanoid, developed as a final project for Bar-Ilan University's Object-Oriented Programming course. Guide the paddle to keep the balls in play and clear the board.

## Gameplay

- One fixed board contains 57 blocks in six colored rows. The game starts with three balls in play at once; there is no separate lives counter, level progression, or power-ups.
- Use the **left and right arrow keys** to move the paddle. It wraps around the sides of the screen, and its five regions influence a ball's bounce.
- A ball changes to a block's color when it removes that block. A ball still bounces off a matching-color block, but does not remove it or score points.
- Each removed block awards 5 points. Clearing all blocks wins the game and adds a 100-point bonus; losing all three balls ends the game. The final score is printed to the console.

## Architecture

- `Geometry` provides `Point`, `Line`, and `Rectangle`; `Calculations` contains `Velocity`, `CollisionInfo`, and `Counter`. Together they support a custom 2D collision engine.
- `GameEnvironment` tests a ball's movement line against collidable rectangles and selects the nearest intersection. The hit object determines the resulting velocity.
- `GameObjects` defines the `Sprite` and `Collidable` interfaces and implements balls, blocks, the paddle, and the score display. `Game` manages the objects and animation loop.
- `Observes` implements the **Observer pattern**: blocks implement `HitNotifier` and notify `HitListener` implementations to remove blocks or balls and track the score. `Tests` contains a diagnostic hit listener.

## Build and run

Requirements: a JDK, a graphical desktop environment, and Apache Ant for the Ant commands. The `lib` directory includes the BIU OOP graphics library, Checkstyle, and its configuration.

From the project root, using Ant:

```sh
ant compile && ant run
```

On Windows PowerShell, run `ant compile` followed by `ant run` as separate commands. `ant run` also compiles automatically. Run `ant check` to check the Java source with the included Checkstyle configuration.

Without Ant, on Windows PowerShell:

```powershell
New-Item -ItemType Directory -Force bin | Out-Null
javac -cp "lib\biuoop-1.4.jar" -d bin (Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp "bin;lib\biuoop-1.4.jar" BreakoutGame
```

On macOS or Linux:

```sh
mkdir -p bin
find src -name '*.java' -exec javac -cp lib/biuoop-1.4.jar -d bin {} +
java -cp "bin:lib/biuoop-1.4.jar" BreakoutGame
```

The window opens when the game starts; the result and final score appear in the terminal.
