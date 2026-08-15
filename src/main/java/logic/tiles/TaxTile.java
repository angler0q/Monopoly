package logic.tiles;

import logic.model.Game;
import logic.model.Player;

public class TaxTile extends Tile {
    private int taxAmount;

    public TaxTile(String name, int taxAmount) {
        super(name);
        this.taxAmount = taxAmount;
    }
    public int getTaxAmount() {
        return taxAmount;
    }

    @Override
    public void onLand(Player player, Game game) {
        player.pay(taxAmount);
    }
}
