package logic.tiles;

import logic.model.Game;
import logic.model.Player;

public class GoTile extends Tile {
    public GoTile(String name) {
        super(name);
    }

    @Override
    public void onLand(Player player, Game game) {
    }
}

