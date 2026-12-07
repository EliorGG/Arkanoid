package GameObjects;

import java.awt.Color;

import Calculations.Velocity;
import Calculations.CollisionInfo;
import Geometry.Line;
import Geometry.Point;
import Game.GameEnvironment;
import Game.Game;
import biuoop.DrawSurface;

/**
 * moving ball object class with implementations of basic operations and more.
 */
public class Ball implements Sprite {
    private Point center;
    private final int radius;
    private Color color;
    private Velocity velocity;
    private GameEnvironment environment;

    /**
     * constructor.
     *
     * @param center      center point of the ball
     * @param r           ball's radius
     * @param color       ball's color
     * @param velocity    ball's velocity
     * @param environment list of all the object that the ball can collide with
     */
    public Ball(Point center, int r, Color color, Velocity velocity, GameEnvironment environment) {
        this.center = new Point(center.getX(), center.getY());
        this.radius = r;
        this.color = new Color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
        this.velocity = new Velocity(velocity.getDx(), velocity.getDy());
        this.environment = environment;
    }

    /**
     * @param x     x coordinate of ball center
     * @param y     y coordinate of ball center
     * @param r     ball's radius
     * @param color ball's color
     *              constructor
     */
    public Ball(int x, int y, int r, Color color) {
        this.center = new Point(x, y);
        this.radius = r;
        this.color = new Color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
        this.velocity = new Velocity(0, 0);
    }

    /**
     * @return x coordinate of ball center
     */
    public int getX() {
        return (int) this.center.getX();
    }

    /**
     * @return y coordinate of ball center
     */
    public int getY() {
        return (int) this.center.getY();
    }

    /**
     * @return ball's radius
     */
    public int getSize() {
        return this.radius;
    }


    /**
     * @return ball's color
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * @param color new color
     */
    public void setColor(Color color) {
        this.color = new Color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }

    /**
     * @param surface draw surface
     *                draw the ball on the given DrawSurface
     */
    @Override
    public void drawOn(DrawSurface surface) {
        surface.setColor(this.color);
        surface.fillCircle(this.getX(), this.getY(), this.radius);
        surface.setColor(Color.BLACK);
        surface.drawCircle(this.getX(), this.getY(), this.radius);
    }

    /**
     * @param v given velocity object to set
     */
    public void setVelocity(Velocity v) {
        this.velocity = new Velocity(v.getDx(), v.getDy());
    }

    /**
     * @param dx x component of the velocity to set
     * @param dy y component of the velocity to set
     */
    public void setVelocity(double dx, double dy) {
        this.velocity = new Velocity(dx, dy);
    }

    /**
     * @return ball's velocity
     */
    public Velocity getVelocity() {
        return new Velocity(this.velocity.getDx(), this.velocity.getDy());
    }

    /**
     * getting collision info from game environment then calculate next point and changes the velocity if needed.
     */
    public void moveOneStep() {
        Line trajectory = new Line(this.center, this.getNextPoint());
        CollisionInfo info = environment.getClosestCollision(trajectory);
        if (info == null) {
            this.center = new Point(trajectory.end().getX(), trajectory.end().getY());
        } else {
            Velocity oldVelocity = this.velocity;
            Velocity newVelocity = info.collisionObject().hit(this, info.collisionPoint(), oldVelocity);

            double ox = oldVelocity.getDx(), oy = oldVelocity.getDy();
            double mag = Math.hypot(ox, oy);
            if (mag == 0) {
                mag = 1;
            }
            double ux = ox / mag, uy = oy / mag;
            double eps = 0.1;
            Point cp = info.collisionPoint();
            this.center = new Point(
                    cp.getX() - ux * eps,
                    cp.getY() - uy * eps
            );

            this.velocity = newVelocity;
        }

    }

    /**
     * notify the sprite that time has passed.
     */
    @Override
    public void timePassed() {
        this.moveOneStep();
    }

    /**
     * @param g game object for adding the ball to.
     */
    public void addToGame(Game g) {
        g.addSprite(this);
    }

    /**
     * @param game a game to remove the ball from.
     */
    public void removeFromGame(Game game) {
        game.removeSprite(this);
    }

    /**
     * @return next point after applying velocity
     */
    private Point getNextPoint() {
        return this.velocity.applyToPoint(this.center);
    }
}