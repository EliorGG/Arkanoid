package Geometry;

import biuoop.DrawSurface;
import java.awt.Color;
import java.util.ArrayList;

/**
 * rectangle object that apply shape logic on the objects int the game.
 */
public class Rectangle {
    private Point upperLeft;
    private double width;
    private double height;

    /**
     * constructor.
     *
     * @param upperLeft upper left point
     * @param width     width
     * @param height    height
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = new Point(upperLeft.getX(), upperLeft.getY());
        this.width = width;
        this.height = height;
    }

    /**
     * @param line line
     * @return a (possibly empty) List of intersection points with the specified line.
     */
    public java.util.List<Point> intersectionPoints(Line line) {
        ArrayList<Point> intersectionPoints = new ArrayList<Point>();
        Line[] lines = this.getLines();
        for (Line l : lines) {
            Point p = line.intersectionWith(l);
            if (p != null) {
                intersectionPoints.add(p);
            }
        }
        return intersectionPoints;
    }

    /**
     * @return the width rectangle
     */
    public double getWidth() {
        return width;
    }

    /**
     * @return the height rectangle
     */
    public double getHeight() {
        return height;
    }

    /**
     * @return the upper-left point of the rectangle.
     */
    public Point getUpperLeft() {
        return new Point(upperLeft.getX(), upperLeft.getY());
    }

    /**
     * @param d     surface to draw on
     * @param color a color to draw the rectangle with
     */
    public void drawOn(DrawSurface d, Color color) {
        d.setColor(color);
        d.fillRectangle((int) this.getUpperLeft().getX(),
                (int) this.getUpperLeft().getY(), (int) this.getWidth(), (int) this.getHeight());
        d.setColor(Color.BLACK);
        d.drawRectangle((int) this.getUpperLeft().getX(),
                (int) this.getUpperLeft().getY(), (int) this.getWidth(), (int) this.getHeight());
    }


    /**
     * @return array with all the four points of the rectangle.
     */
    private Point[] getVertices() {
        Point[] vertices = new Point[4];
        vertices[0] = new Point(upperLeft.getX(), upperLeft.getY());
        vertices[1] = new Point(upperLeft.getX() + width, upperLeft.getY());
        vertices[2] = new Point(upperLeft.getX() + width, upperLeft.getY() + height);
        vertices[3] = new Point(upperLeft.getX(), upperLeft.getY() + height);
        return vertices;
    }

    /**
     * @return array with all the four sides of the rectangle.
     */
    private Line[] getLines() {
        Line[] lines = new Line[4];
        Point[] vertices = this.getVertices();
        lines[0] = new Line(vertices[0], vertices[1]);
        lines[1] = new Line(vertices[1], vertices[2]);
        lines[2] = new Line(vertices[2], vertices[3]);
        lines[3] = new Line(vertices[3], vertices[0]);
        return lines;
    }
}