package GameObjects;

import biuoop.DrawSurface;

/**
 * interface for all the sprites in the game.
 */
public interface Sprite {
    /**
     * draw the sprite to the screen.
     * @param d draw surface
     */
    void drawOn(DrawSurface d);

    /**
     * notify the sprite that time has passed.
     */
    void timePassed();
}