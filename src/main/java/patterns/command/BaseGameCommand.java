package patterns.command;

import logic.model.Player;
import patterns.mvp.model.GameModel;

public abstract class BaseGameCommand implements GameCommand {
    protected final GameModel model;

    protected BaseGameCommand(GameModel model) {
        this.model = model;
    }

    protected void setMessage(String message) {
        model.setLastMessage(message);
    }

    protected Player currentPlayer() {
        return model.getCurrentPlayer();
    }
}