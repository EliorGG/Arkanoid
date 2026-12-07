package Game;

import Calculations.CollisionInfo;
import GameObjects.Collidable;
import Geometry.Line;
import Geometry.Point;

import java.util.ArrayList;

/**
 * object that contains all the collidables in the game.
 */
public class GameEnvironment {
    private ArrayList<Collidable> collidables;

    /**
     * constructor.
     */
    public GameEnvironment() {
        this.collidables = new ArrayList<Collidable>();
    }


    /**
     * add the given collidable to the environment.
     *
     * @param c collidable
     */
    public void addCollidable(Collidable c) {
        this.collidables.add(c);
    }

    /**
     * @param c collidable to remove form the collection.
     */
    public void removeCollidable(Collidable c) {
        collidables.remove(c);
    }

    /**
     * @param trajectory Assume an object moving from line.start() to line.end().
     * @return If this object will not collide with any of the collidables in this collection, return null.
     * Else, return the information about the closest collision that is going to occur.
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        CollisionInfo closestCollision = null;
        double minDistance = Double.MAX_VALUE;
        for (Collidable currentCollidable : this.collidables) {
            Point closestPointToTrajectory =
                    trajectory.closestIntersectionToStartOfLine(currentCollidable.getCollisionRectangle());
            if (closestPointToTrajectory == null) {
                continue;
            }
            double curDist = trajectory.start().distance(closestPointToTrajectory);
            if (curDist < minDistance) {
                minDistance = curDist;
                closestCollision = new CollisionInfo(closestPointToTrajectory, currentCollidable);
            }
        }
        return closestCollision;
    }
}