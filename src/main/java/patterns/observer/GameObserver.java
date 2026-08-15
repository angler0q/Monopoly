package patterns.observer;

/**
 * Observer interface for receiving game state updates.
 */
public interface GameObserver {

    /**
     * Called when the game state changes.
     */
    void onGameChanged();
}