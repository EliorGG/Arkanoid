package Game;

import GameObjects.Sprite;
import biuoop.DrawSurface;
import java.util.ArrayList;

/**
 * object that contains all the sprites in the game.
 */
public class SpriteCollection {
    private ArrayList<Sprite> sprites;

    /**
     * constructor.
     */
    public SpriteCollection() {
        this.sprites = new ArrayList<>();
    }


    /**
     * @param s sprite to add for the collection
     */
    public void addSprite(Sprite s) {
        this.sprites.add(s);
    }

    /**
     * @param s sprite to remove form the collection.
     */
    public void removeSprite(Sprite s) {
        sprites.remove(s);
    }

    /**
     * call timePassed() on all sprites.
     */
    public void notifyAllTimePassed() {
        ArrayList<Sprite> copy = new ArrayList<>(this.sprites);
        for (Sprite s : copy) {
            s.timePassed();
        }
    }

    /**
     * call drawOn(d) on all sprites.
     *
     * @param d DrawSurface
     */
    public void drawAllOn(DrawSurface d) {
        for (Sprite s : this.sprites) {
            s.drawOn(d);
        }
    }
}