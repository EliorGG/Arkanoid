package Game;

import Calculations.Counter;
import Calculations.Velocity;
import GameObjects.Sprite;
import GameObjects.Collidable;
import GameObjects.Ball;
import GameObjects.Block;
import GameObjects.Paddle;
import GameObjects.ScoreIndicator;
import Geometry.Point;
import Geometry.Rectangle;
import Observes.BallRemover;
import Observes.BlockRemover;
import Observes.ScoreTrackingListener;
import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;
import java.awt.Color;

/**
 * object that's holds all the info about a game and all the objects int it.
 */
public class Game {
    private SpriteCollection sprites;
    private GameEnvironment environment;
    private GUI gui;
    private Counter remainingBlocks;
    private Counter remainingBalls;
    private Counter score;

    /**
     * constructor.
     */
    public Game() {
        this.sprites = new SpriteCollection();
        this.environment = new GameEnvironment();
        this.gui = new GUI("Arkanoid", 800, 600);
        this.remainingBlocks = new Counter();
        this.remainingBalls = new Counter();
        this.score = new Counter();
    }

    /**
     * @param c a collidable to add the game
     */
    public void addCollidable(Collidable c) {
        this.environment.addCollidable(c);
    }

    /**
     * @param c collidable to remove from the game
     */
    public void removeCollidable(Collidable c) {
        environment.removeCollidable(c);
    }

    /**
     * @param s sprite to remove from the game
     */
    public void removeSprite(Sprite s) {
        sprites.removeSprite(s);
    }

    /**
     * @param s a sprite to add the game.
     */
    public void addSprite(Sprite s) {
        this.sprites.addSprite(s);
    }

    /**
     * Initialize a new game: create the Blocks and Ball (and Paddle)
     * and add them to the game.
     */
    public void initialize() {
        this.addBalls();
        this.addPaddle();
        this.addBorders();
        this.addBlocks();
        this.addScoreIndicator();
    }

    /**
     * Run the game -- start the animation loop.
     */
    public void run() {
        Sleeper sleeper = new Sleeper();
        int framesPerSecond = 60;
        int millisecondsPerFrame = 1000 / framesPerSecond;
        while (true) {
            long startTime = System.currentTimeMillis(); // timing

            DrawSurface d = gui.getDrawSurface();
            this.drawBackground(d);
            this.sprites.drawAllOn(d);
            gui.show(d);
            this.sprites.notifyAllTimePassed();

            // timing
            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
            if (remainingBlocks.getValue() == 0 || remainingBalls.getValue() == 0) {
                if (remainingBlocks.getValue() == 0) {
                    System.out.println("You Win!");
                    score.increase(100);
                } else {
                    System.out.println("Game Over!");
                }
                System.out.println("Your score is: " + score.getValue());
                gui.close();
                return;
            }
        }
    }

    private void addBorders() {
        Block b1 = new Block(new Rectangle(new Point(0, 20), 800, 30), Color.GRAY);
        Block b2 = new Block(new Rectangle(new Point(0, 20), 20, 600), Color.GRAY);
        Block b3 = new Block(new Rectangle(new Point(0, 580), 800, 20), Color.GRAY);
        Block b4 = new Block(new Rectangle(new Point(780, 20), 20, 600), Color.GRAY);
        b1.addToGame(this);
        b2.addToGame(this);
        b3.addToGame(this);
        b4.addToGame(this);

        b3.addHitListener(new BallRemover(this, remainingBalls));
    }

    /**
     * creates the balls and adding them into the game.
     */
    private void addBalls() {
        Ball b1 = new Ball(new Point(400, 300), 5, Color.BLACK, new Velocity(2, -2), this.environment);
        Ball b2 = new Ball(new Point(420, 320), 5, Color.BLACK, new Velocity(2, -2), this.environment);
        Ball b3 = new Ball(new Point(440, 340), 5, Color.BLACK, new Velocity(2, -2), this.environment);
        b1.addToGame(this);
        b2.addToGame(this);
        b3.addToGame(this);
        remainingBalls.increase(3);
    }

    /**
     * create the paddles and adding it into the game.
     */
    private void addPaddle() {
        Paddle paddle = new Paddle(gui.getKeyboardSensor(), new Rectangle(new Point(340, 564), 150, 17), Color.YELLOW);
        paddle.addToGame(this);
    }

    /**
     * creating the score indicator and adding it into the game.
     */
    private void addScoreIndicator() {
        ScoreIndicator scoreIndi = new ScoreIndicator(score, new Rectangle(new Point(0, 0), 800, 20));
        scoreIndi.addToGame(this);
    }

    /**
     * @param d draw surface
     */
    private void drawBackground(DrawSurface d) {
        d.setColor(Color.BLUE);
        d.fillRectangle(0, 0, 800, 600);
    }

    /**
     * creates the blocks and adding into the game.
     */
    private void addBlocks() {
        int offset = 20;
        int rows = 6;
        int maxCols = 12;
        int blockW = 50;
        int blockH = 25;
        Color[] colors = {Color.CYAN, Color.RED, Color.YELLOW, Color.ORANGE, Color.PINK, Color.GREEN};
        for (int row = 0; row < rows; row++) {
            int cols = maxCols - row;
            for (int col = 0; col < cols; col++) {
                int x = offset + row * blockW + col * blockW + 160;
                int y = offset + row * blockH + 60;
                Rectangle r = new Rectangle(new Point(x, y), blockW, blockH);
                Block b = new Block(r, colors[row]);

                b.addHitListener(new BlockRemover(this, remainingBlocks));
                b.addHitListener(new ScoreTrackingListener(score));

                b.addToGame(this);
                remainingBlocks.increase(1);
            }
        }
    }
}