package Tests;

import GameObjects.Ball;
import GameObjects.Block;
import Observes.HitListener;

/**
 * test listener.
 */
public class PrintingHitListener implements HitListener {
    private static int counter = 0;

    /**
     * @param beingHit beingHit object is the object that's getting hit.
     * @param hitter   the Ball that's doing the hitting.
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        counter++;
        System.out.println("A Block was hit." + counter);
    }
}