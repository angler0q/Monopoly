package logic.tiles;

import logic.model.Game;
import logic.model.Player;

public class FreeParkingTile extends Tile {
    public FreeParkingTile(String name) {
        super(name);
    }

    @Override
    public void onLand(Player player, Game game) {
    }
}