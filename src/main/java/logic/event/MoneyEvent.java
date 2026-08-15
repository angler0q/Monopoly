package logic.event;

import logic.model.Game;
import logic.model.Player;

public class MoneyEvent implements GameEvent {
    private final int amount;

    public MoneyEvent(int amount) {
        this.amount = amount;
    }

    @Override
    public void apply(Player player, Game game) {
        if (amount >= 0) {
            player.receive(amount);
            System.out.println("Player received $" + amount);
        } else {
            player.pay(Math.abs(amount));
            System.out.println("Player paid $" + Math.abs(amount));
        }
    }
}