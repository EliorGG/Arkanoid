package Calculations;

import GameObjects.Collidable;
import Geometry.Point;

/**
 * object that's holds info about a collision.
 */
public class CollisionInfo {
    private Point collisionPoint;
    private Collidable collisionObject;

    /**
     * constructor.
     * @param collisionPoint collision point
     * @param collisionObject a collidable that the collision accrued with.
     */
    public CollisionInfo(Point collisionPoint, Collidable collisionObject) {
        this.collisionPoint = new Point(collisionPoint.getX(), collisionPoint.getY());
        this.collisionObject = collisionObject;
    }

    /**
     * @return point at which the collision occurs.
     */
    public Point collisionPoint() {
        return new Point(this.collisionPoint.getX(), this.collisionPoint.getY());
    }

    /**
     * @return collidable object involved in the collision.
     */
    public Collidable collisionObject() {
        return this.collisionObject;
    }
}