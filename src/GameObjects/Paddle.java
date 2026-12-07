package GameObjects;

import Calculations.Velocity;
import Geometry.Point;
import Geometry.Rectangle;
import Game.Game;
import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import java.awt.Color;

/**
 * paddle object to control where the ball will go.
 */
public class Paddle implements Sprite, Collidable {
    private biuoop.KeyboardSensor keyboard;
    private Rectangle rect;
    private Color color;

    /**
     * constructor.
     *
     * @param keyboard keyboard to control on the paddle
     * @param rect     paddle shape
     * @param color    paddle color
     */
    public Paddle(biuoop.KeyboardSensor keyboard, Rectangle rect, Color color) {
        this.keyboard = keyboard;
        this.rect = new Rectangle(rect.getUpperLeft(), rect.getWidth(), rect.getHeight());
        this.color = new Color(color.getRed(), color.getGreen(), color.getBlue(), 255);
    }

    /**
     * moving the paddle onw step left.
     */
    private void moveLeft() {
        double newX = this.rect.getUpperLeft().getX() - 5;
        if (newX + this.rect.getWidth() < 20) {
            newX = 780;
        }
        this.rect = new Rectangle(
                new Point(newX, this.rect.getUpperLeft().getY()),
                this.rect.getWidth(),
                this.rect.getHeight()
        );
    }

    /**
     * moving the paddle onw step right.
     */
    private void moveRight() {
        double newX = this.rect.getUpperLeft().getX() + 5;
        if (newX > 780) {
            newX = -rect.getWidth();
        }
        this.rect = new Rectangle(
                new Point(newX, this.rect.getUpperLeft().getY()),
                this.rect.getWidth(),
                this.rect.getHeight()
        );
    }

    /**
     * notify the sprite that time has passed.
     */
    @Override
    public void timePassed() {
        if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            moveLeft();
        }
        if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            moveRight();
        }
    }

    /**
     * draw the sprite to the screen.
     *
     * @param d draw surface
     */
    @Override
    public void drawOn(DrawSurface d) {
        this.rect.drawOn(d, this.color);
    }

    /**
     * @return the "collision shape" of the object.
     */
    @Override
    public Rectangle getCollisionRectangle() {
        return new Rectangle(rect.getUpperLeft(), rect.getWidth(), rect.getHeight());
    }

    /**
     * Notify the object that we collided with it at collisionPoint with
     * a given velocity.
     *
     * @param collisionPoint  collision point
     * @param currentVelocity current velocity of the ball
     * @return new velocity expected after the hit (based on the force the object inflicted on us).
     */
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        // compute current speed
        double dx = currentVelocity.getDx(), dy = currentVelocity.getDy();
        double speed = Math.hypot(dx, dy);

        // rectangle bounds
        double left = rect.getUpperLeft().getX();
        double right = left + rect.getWidth();
        double top = rect.getUpperLeft().getY();
        double bottom = top + rect.getHeight();

        // side edge collision → invert horizontal component
        if (Point.doubleEquals(collisionPoint.getX(), left)
                || Point.doubleEquals(collisionPoint.getX(), right)) {
            return new Velocity(-dx, dy);
        }

        // otherwise it's a top-surface hit → compute region-based bounce
        double relativeX = collisionPoint.getX() - left;
        int region = (int) (relativeX / (rect.getWidth() / 5.0));
        region = Math.max(0, Math.min(4, region));

        // incoming angle (atan2 takes (y, x))
        double incomingAngle = Math.toDegrees(Math.atan2(dy, dx));
        // reflect over horizontal
        double baseAngle = 180 - incomingAngle;
        // offsets for the five regions
        double[] offsets = {-60, -30, 0, 30, 60};
        double newAngle = baseAngle + offsets[region];

        return Velocity.fromAngleAndSpeed(newAngle, speed);
    }


    /**
     * @param g Add this paddle to the game.
     */
    public void addToGame(Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
}