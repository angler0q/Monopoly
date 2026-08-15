package patterns.state;

import patterns.mvp.model.GameModel;

/**
 * Represents a turn state in the game.
 * Each state controls which actions are allowed during a player's turn.
 */
public interface TurnState {

    /**
     * Handles the roll action for the current state.
     * By default, rolling is not allowed.
     *
     * @param model current game model
     */
    default void roll(GameModel model) {
        model.setLastMessage("Cannot roll now");
    }

    /**
     * Handles the buy action for the current state.
     * By default, buying is not allowed.
     *
     * @param model current game model
     */
    default void buy(GameModel model) {
        model.setLastMessage("Cannot buy now");
    }

    /**
     * Handles the end turn action for the current state.
     * By default, ending the turn is not allowed.
     *
     * @param model current game model
     */
    default void endTurn(GameModel model) {
        model.setLastMessage("Cannot end turn now");
    }

    String getName();
}