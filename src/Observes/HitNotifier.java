package Observes;

/**
 * an interface for objects that should notify hit listeners.
 */
public interface HitNotifier {
    /**
     * Add hl as a listener to hit events.
     * @param hl hit listener
     */
    void addHitListener(HitListener hl);

    /**
     * Remove hl from the list of listeners to hit events.
     * @param hl hit listener
     */
    void removeHitListener(HitListener hl);
}