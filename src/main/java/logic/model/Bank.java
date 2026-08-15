package logic.model;

import logic.tiles.Property;

import java.io.Serializable;

public class Bank implements Serializable {
    private static final long serialVersionUID = 1L;

    public void giveMoney(Player player, int amount) {
        player.receive(amount);
    }

    public void takeMoney(Player player, int amount) {
        player.pay(amount);
    }

    public void sellProperty(Player player, Property property) {
        player.buyProperty(property);
    }

}
