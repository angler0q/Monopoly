package logic.event;

import logic.model.Game;
import logic.model.Player;

public class GoToTileEvent implements GameEvent {
    private final int tileIndex;

    public GoToTileEvent(int tileIndex) {
        this.tileIndex = tileIndex;
    }

    @Override
    public void apply(Player player, Game game) {
        player.setPosition(tileIndex);
        game.getBoard().getTile(tileIndex).onLand(player, game);
    }
}
