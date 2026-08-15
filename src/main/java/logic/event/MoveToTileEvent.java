package logic.event;

import logic.model.Game;
import logic.model.Player;

public class MoveToTileEvent implements GameEvent {
    private int position;

    public MoveToTileEvent(int position) {
        this.position = position;
    }

    @Override
    public void apply(Player player, Game game) {
        player.setPosition(position);
        game.getBoard().getTile(position).onLand(player, game);
    }
}
