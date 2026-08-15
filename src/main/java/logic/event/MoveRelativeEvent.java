package logic.event;

import logic.model.Game;
import logic.model.Player;

public class MoveRelativeEvent implements GameEvent {
    private final int steps;

    public MoveRelativeEvent(int steps) {
        this.steps = steps;
    }

    @Override
    public void apply(Player player, Game game) {
        int boardSize = game.getBoard().getSize();
        int newPosition = player.getPosition() + steps;

        if (newPosition < 0) {
            newPosition += boardSize;
        }

        if (newPosition >= boardSize) {
            newPosition %= boardSize;
        }

        player.setPosition(newPosition);
        game.getBoard().getTile(newPosition).onLand(player, game);
    }
}
