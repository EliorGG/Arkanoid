package GameObjects;

import Calculations.Counter;
import Game.Game;
import Geometry.Rectangle;
import biuoop.DrawSurface;

import java.awt.Color;

/**
 * score indicator object to show on the screen.
 */
public class ScoreIndicator implements Sprite {
    private Counter score;
    private Rectangle rect;

    /**
     * @param score a counter object of the score(changes outside throw running of the program)
     * @param rect rectangle
     */
    public ScoreIndicator(Counter score, Rectangle rect) {
        this.score = score;
        this.rect = new Rectangle(rect.getUpperLeft(), rect.getWidth(), rect.getHeight());
    }

    /**
     * @param g a game for adding indicator to
     */
    public void addToGame(Game g) {
        g.addSprite(this);
    }

    /**
     * @param d draw surface
     */
    @Override
    public void drawOn(DrawSurface d) {
        rect.drawOn(d, Color.YELLOW);
        d.setColor(Color.BLACK);
        d.drawText(400, 12, "Score: " + score.getValue(), 15);
    }

    /**
     * notify the sprite that time has passed.
     */
    @Override
    public void timePassed() {

    }
}
