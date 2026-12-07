package Calculations;

/**
 * counter objects to track objects counts on the game.
 */
public class Counter {
    private int count;

    /**
     * constructor.
     */
    public Counter() {
        count = 0;
    }

    /**
     * @param number number to add to the count
     */
    public void increase(int number) {
        count += number;
    }

    /**
     * @param number subtract number from current count.
     */
    public void decrease(int number) {
        count -= number;
        if (count < 0) {
            count = 0;
        }
    }

    /**
     * @return current count.
     */
    public int getValue() {
        return count;
    }
}