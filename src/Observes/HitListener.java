package Observes;

import GameObjects.Ball;
import GameObjects.Block;

/**
 * an interface for hit listeners.
 */
public interface HitListener {
    /**
     * This method is called whenever the beingHit object is hit.
     * @param beingHit beingHit object is the object that's getting hit.
     * @param hitter the Ball that's doing the hitting.
     */
    void hitEvent(Block beingHit, Ball hitter);
}
