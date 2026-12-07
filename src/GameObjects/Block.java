package GameObjects;

import Calculations.Velocity;
import Geometry.Point;
import Geometry.Rectangle;
import Observes.HitListener;
import Observes.HitNotifier;
import Game.Game;
import biuoop.DrawSurface;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * static blocks that the ball will collide with.
 */
public class Block implements Collidable, Sprite, HitNotifier {
    private Rectangle rect;
    private Color color;
    private List<HitListener> hitListeners;

    /**
     * constructor.
     *
     * @param rect  block's shape
     * @param color block's color
     */
    public Block(Rectangle rect, Color color) {
        this.rect = new Rectangle(rect.getUpperLeft(), rect.getWidth(), rect.getHeight());
        this.color = new Color(color.getRed(), color.getGreen(), color.getBlue(), 255);
        hitListeners = new ArrayList<>();
    }

    /**
     * @return the "collision shape" of the object.
     */
    @Override
    public Rectangle getCollisionRectangle() {
        return new Rectangle(rect.getUpperLeft(), rect.getWidth(), rect.getHeight());
    }

    /**
     * @return current block's color
     */
    public Color getColor() {
        return new Color(this.color.getRed(), this.color.getGreen(), this.color.getBlue(), this.color.getAlpha());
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
        Velocity newVelocity = new Velocity(currentVelocity.getDx(), currentVelocity.getDy());
        double left = this.rect.getUpperLeft().getX();
        double right = this.rect.getWidth() + left;
        double top = this.rect.getUpperLeft().getY();
        double bottom = this.rect.getHeight() + top;
        boolean hitFlag = false;
        // Hit vertical edges?
        if (Point.doubleEquals(collisionPoint.getX(), left) || Point.doubleEquals(collisionPoint.getX(), right)) {
            newVelocity.setDx(-currentVelocity.getDx());
            hitFlag = true;
        }
        // Hit horizontal edges?
        if (Point.doubleEquals(collisionPoint.getY(), top) || Point.doubleEquals(collisionPoint.getY(), bottom)) {
            newVelocity.setDy(-currentVelocity.getDy());
            hitFlag = true;
        }
        if (hitFlag && !ballColorMatch(hitter)) {
            this.notifyHit(hitter);
        }
        return newVelocity;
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
     * notify the sprite that time has passed.
     */
    @Override
    public void timePassed() {
        return;
    }

    /**
     * @param g game object for adding the block to.
     */
    public void addToGame(Game g) {
        g.addCollidable(this);
        g.addSprite(this);
    }

    /**
     * @param other another ball to compare his color with.
     * @return true if this ball and other ball have the same color and false otherwise
     */
    public boolean ballColorMatch(Ball other) {
        return this.color.equals(other.getColor());
    }

    /**
     * @param game a game to remove the ball from
     */
    public void removeFromGame(Game game) {
        game.removeCollidable(this);
        game.removeSprite(this);
    }

    @Override
    public void addHitListener(HitListener hl) {
        hitListeners.add(hl);
    }

    @Override
    public void removeHitListener(HitListener hl) {
        hitListeners.remove(hl);
    }

    private void notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        List<HitListener> listeners = new ArrayList<HitListener>(this.hitListeners);
        // Notify all listeners about a hit event:
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }
}
