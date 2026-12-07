package Observes;

import Calculations.Counter;
import GameObjects.Ball;
import GameObjects.Block;

/**
 * listener to track the score amount.
 */
public class ScoreTrackingListener implements HitListener {
    private Counter currentScore;

    /**
     * @param scoreCounter score counter refrence
     */
    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }

    /**
     * This method is called whenever the beingHit object is hit.
     * @param beingHit beingHit object is the object that's getting hit.
     * @param hitter the Ball that's doing the hitting.
     * adding 5 points to score
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        currentScore.increase(5);
    }
}
