package logic.tiles;

import logic.model.Game;
import logic.model.Player;

public class JailTile extends Tile {
    public JailTile(String name) {
        super(name);
    }

    @Override
    public void onLand(Player player, Game game) {
    }
}
