package logic.tiles;

import logic.model.Game;
import logic.model.Player;

public class GoToJailTile extends Tile {
    public GoToJailTile(String name) {
        super(name);
    }

    @Override
    public void onLand(Player player, Game game) {
        player.setPosition(10);
        player.goToJail();
    }
}
