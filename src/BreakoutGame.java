import Game.Game;

/**
 * main class that's run the game.
 */
public class BreakoutGame {
    /**
     * @param args CLA
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.initialize();
        game.run();
    }
}
