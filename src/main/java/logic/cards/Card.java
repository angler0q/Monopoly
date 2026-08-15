package logic.cards;

import logic.event.GameEvent;
import logic.model.Game;
import logic.model.Player;

import java.io.Serializable;

public abstract class Card implements Serializable {
    private final String description;
    private final GameEvent event;

    public Card(String description, GameEvent event) {
        this.description = description;
        this.event = event;
    }

    public String getDescription() {
        return description;
    }

    public GameEvent getEvent() {
        return event;
    }

    public void apply(Player player, Game game) {
        System.out.println("Card: " + description);
        event.apply(player, game);
    }
}

