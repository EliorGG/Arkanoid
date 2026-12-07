package Geometry;

/**
 * Line object class with implementations of basic operations.
 */
public class Line {
    private final Point start;
    private final Point end;

    /**
     * constructor.
     *
     * @param start starting point of the line
     * @param end   end point of the line
     */
    public Line(Point start, Point end) {
        this.start = new Point(start.getX(), start.getY());
        this.end = new Point(end.getX(), end.getY());
    }

    /**
     * constructor.
     *
     * @param x1 first point x cords
     * @param y1 first point y cords
     * @param x2 second point x cords
     * @param y2 second point y cords
     */
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    /**
     * compute the length of the line.
     *
     * @return line's length
     */
    public double length() {
        return this.start.distance(this.end);
    }

    /**
     * @return the middle point of the line
     */
    public Point middle() {
        return new Point((this.start.getX() + this.end.getX()) / 2, (this.start.getY() + this.end.getY()) / 2);
    }

    /**
     * @return the start point of the line
     */
    public Point start() {
        return new Point(this.start.getX(), this.start.getY());
    }

    /**
     * @return the end point of the line
     */
    public Point end() {
        return new Point(this.end.getX(), this.end.getY());
    }

    /**
     * @param other line to find intersection with
     * @return true if the lines intersect, false otherwise
     */
    public boolean isIntersecting(Line other) {
        return this.intersectionWith(other) != null || this.haveInfiniteIntersection(other);
    }

    /**
     * @param other1 first line to find intersection with
     * @param other2 second line to find intersection with
     * @return true if this 2 lines intersect with this line, false otherwise
     */
    public boolean isIntersecting(Line other1, Line other2) {
        return this.isIntersecting(other1) && this.isIntersecting(other2);
    }

    /**
     * @param other line to compute intersection with
     * @return the intersection point if the lines intersect, and null otherwise.
     */
    public Point intersectionWith(Line other) {
        //one of lines is a point (according to the forum we are supposed to return there is no intersection:
        if (this.isPoint() || other.isPoint()) {
            return null;
        }
        //infinite intersections:
        if (this.haveInfiniteIntersection(other)) {
            return null;
        }
        //intersect at edge(infinite intersect case is already checked):
        if (this.start.equals(other.start) || this.start.equals(other.end)) {
            return new Point(this.start.getX(), this.start.getY());
        }
        if (this.end.equals(other.end) || this.end.equals(other.start)) {
            return new Point(this.end.getX(), this.end.getY());
        }
        //parallel
        if (this.isVertical() && other.isVertical()) {
            return null;
        }
        if (!this.isVertical() && !other.isVertical() && Point.doubleEquals(this.getSlope(), other.getSlope())) {
            return null;
        }
        //classic case:
        double x1 = this.start.getX(), x2 = this.end.getX(), y1 = this.start.getY(), y2 = this.end.getY();
        double x3 = other.start.getX(), x4 = other.end.getX(), y3 = other.start.getY(), y4 = other.end.getY();
        //computing intersection according to wikipedia formula
        double denominator = ((x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4));
        double x = ((x1 * y2 - y1 * x2) * (x3 - x4) - (x1 - x2) * (x3 * y4 - y3 * x4)) / denominator;
        double y = ((x1 * y2 - y1 * x2) * (y3 - y4) - (y1 - y2) * (x3 * y4 - y3 * x4)) / denominator;
        Point p = new Point(x, y);
        //checking if the point is in the range of both lines:
        if (this.isPointOnLine(p) && other.isPointOnLine(p)) {
            return p;
        }
        //Foreign lines:
        return null;
    }


    /**
     * @param other line to compare with
     * @return true if the lines are equal, false otherwise
     */
    public boolean equals(Line other) {
        return (this.start.equals(other.start) && this.end.equals(other.end))
                || this.start.equals(other.end) && this.end.equals(other.start);
    }

    /**
     * @param rect rectangle to check the closest intersection with.
     * @return If this line does not intersect with the rectangle null.
     * Otherwise, return the closest intersection point to the start of the line.
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        if (rect.intersectionPoints(this).isEmpty()) {
            return null;
        }
        Point closest = rect.intersectionPoints(this).get(0);
        for (Point p : rect.intersectionPoints(this)) {
            if (this.start.distance(p) < this.start.distance(closest)) {
                closest = p;
            }
        }
        return closest;
    }


    /**
     * @return the slope of the line
     */
    private double getSlope() {
        return (this.end.getY() - this.start.getY()) / (this.end.getX() - this.start.getX());
    }

    /**
     * @return y-axis intercept. (the b component on y=mx+b equation)
     */
    private double getYIntercept() {
        return this.start.getY() - this.getSlope() * this.start.getX();
    }

    /**
     * @param other line to check if "this" line have infinite intersections with
     * @return true if the lines have infinite intersections
     */
    private boolean haveInfiniteIntersection(Line other) {
        // two points intersect counts as an infinite intersections according to the forum:
        if (this.isPoint() && other.isPoint()) {
            return this.start.equals(other.start);
        }
        if ((this.isPoint() && other.isPointOnLine(this.start))
                || (other.isPoint() && this.isPointOnLine(other.start))) {
            return true;
        }
        if (this.isPoint() || other.isPoint()) {
            return false;
        }
        //if points on the same line on the plane:
        if ((this.isVertical() && other.isVertical() && Point.doubleEquals(this.start.getX(), other.end.getX()))
                || (Point.doubleEquals(this.getSlope(), other.getSlope())
                && Point.doubleEquals(this.getYIntercept(), other.getYIntercept()))) {
            //all cases of infinite intersections with extra acre for edge of line intersection:
            if (this.isPointOnLine(other.end) && this.isPointOnLine(other.start)) {
                return true;
            }
            if (other.isPointOnLine(this.end) && other.isPointOnLine(this.start)) {
                return true;
            }
            if (this.isPointOnLine(other.start) && other.isPointOnLine(this.start) && !other.start.equals(this.start)) {
                return true;
            }
            if (this.isPointOnLine(other.end) && other.isPointOnLine(this.end) && !other.end.equals(this.end)) {
                return true;
            }
            if (this.isPointOnLine(other.start) && other.isPointOnLine(this.end) && !other.start.equals(this.end)) {
                return true;
            }
            if (this.isPointOnLine(other.end) && other.isPointOnLine(this.start) && !other.end.equals(this.start)) {
                return true;
            }
        }
        //not on the same line on the plane:
        return false;
    }

    /**
     * @return true if the line is vertical to x-axis
     */
    private boolean isVertical() {
        return Point.doubleEquals(this.start.getX(), this.end.getX());
    }

    /**
     * @return true if the line is actually 1 point
     */
    private boolean isPoint() {
        return this.start.equals(this.end);
    }

    /**
     * @param p point to check if it's on the line
     * @return if the point p is on the line
     */
    private boolean isPointOnLine(Point p) {
        if (this.isPoint()) {
            return this.start.equals(p);
        }
        double xMax = Math.max(this.start.getX(), this.end.getX());
        double yMax = Math.max(this.start.getY(), this.end.getY());
        double xMin = Math.min(this.start.getX(), this.end.getX());
        double yMin = Math.min(this.start.getY(), this.end.getY());
        return (p.getX() <= xMax && p.getX() >= xMin && p.getY() <= yMax && p.getY() >= yMin)
                && ((Point.doubleEquals(xMax, xMin) && Point.doubleEquals(xMax, p.getX()))
                || Point.doubleEquals(this.getSlope() * p.getX() + this.getYIntercept(), p.getY()));
    }

}