package Observes;

import Calculations.Counter;
import Game.Game;
import GameObjects.Ball;
import GameObjects.Block;

/**
 * listener that's remove ball from the game when invoked.
 */
public class BallRemover implements HitListener {
    private Game game;
    private Counter remainingBalls;

    /**
     * @param game a game to remove the ball from
     * @param remainingBalls remining balls counter reference for being able to update when removing ball
     */
    public BallRemover(Game game, Counter remainingBalls) {
        this.game = game;
        this.remainingBalls = remainingBalls;
    }

    /**
     * This method is called whenever the beingHit object is hit.
     * @param beingHit  beingHit object is the object that's getting hit.
     * @param hitter the Ball that's doing the hitting.
     * removing ball from game and updating balls counter
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        remainingBalls.decrease(1);
        hitter.removeFromGame(game);
    }
}
