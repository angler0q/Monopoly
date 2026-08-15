package logic.tiles;

import logic.model.Game;
import logic.model.Player;

public class RailroadProperty extends Property{

    private static final long serialVersionUID = 1L;

    public RailroadProperty(String name, int price, int baseRent) {
        super(name, price, baseRent);
    }

    @Override
    public void onLand(Player player, Game game) {
        super.onLand(player, game);
    }
}
