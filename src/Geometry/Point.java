package Geometry;

import java.util.Random;

/**
 *  Point object class with implementations of basic operations.
 */
public class Point {
    private final double x;
    private final double y;

    /**
     * constructor.
     * @param x component
     * @param y component
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * @param other point to compute distance with
     * @return the distance of this point to the other point
     */
    public double distance(Point other) {
        return Math.sqrt(Math.pow(other.x - this.x, 2) + Math.pow(other.y - this.y, 2)); }

    /**
     * @param other point to compare with
     * @return true is the points are equal, false otherwise
     */
    public boolean equals(Point other) {
        return Point.doubleEquals(this.x, other.x) && Point.doubleEquals(this.y, other.y); }

    /**
     * @return x value of this point
     */
    public double getX() {
        return this.x; }

    /**
     * @return y value of this point
     */
    public double getY() {
        return this.y; }
    /**
     * This method is a static method because it is a very important action.
     * this method is used in almost all the classes of the project.
     * I chose to put this method in the Point class because it is the most basic class in the project.
     * @param a first double to compare with
     * @param b second double to compare with
     * @return true if a and b are Equal to approximately 0.00001
     */
    public static boolean doubleEquals(double a, double b) {
        return  Math.abs(a - b) < 1e-6;
    }

    /**
     * This method is a static method because it is a very important action.
     * this method is used in almost all the classes of the project.
     * I chose to put this method in the Point class because it is the most basic class in the project.
     * @param min minimum value in range
     * @param max maximum value in range
     * @return random integer between min to max
     */
    public static int getRndInRange(int min, int max) {
        Random rand = new Random();
        return rand.nextInt((max - min) + 1) + min;
    }
}