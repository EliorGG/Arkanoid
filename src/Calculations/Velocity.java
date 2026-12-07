package Calculations;

import Geometry.Point;

/**
 * Velocity specifies the change in position on the `x` and the `y` axes.
 */
public class Velocity {
    private double dx, dy;

    /**
     * @param dx velocity x-component
     * @param dy velocity y-component
     */
    // constructor
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * @return dx
     */
    public double getDx() {
        return dx;
    }

    /**
     * @return dy
     */
    public double getDy() {
        return dy;
    }

    /**
     * @param dx new dx
     */
    public void setDx(double dx) {
        this.dx = dx;
    }

    /**
     * @param dy new dy
     */
    public void setDy(double dy) {
        this.dy = dy;
    }

    /**
     * @param p point to move
     * @return the point after applying the velocity
     */
    // Take a point with position (x,y) and return a new point
    // with position (x+dx, y+dy)
    public Point applyToPoint(Point p) {
        return new Point(p.getX() + this.dx, p.getY() + this.dy);
    }

    /**
     * @param angle angle
     * @param speed speed size
     * @return new velocity
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        double dx = speed * Math.sin(Math.toRadians(angle));
        double dy = speed * Math.cos(Math.toRadians(angle));
        return new Velocity(dx, dy);
    }
}