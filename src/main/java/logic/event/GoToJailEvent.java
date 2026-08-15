package logic.event;

import logic.model.Game;
import logic.model.Player;

public class GoToJailEvent implements GameEvent {

    @Override
    public void apply(Player player, Game game) {
        player.goToJail();
    }
}