package logic.event;

import logic.model.Game;
import logic.model.Player;

import java.io.Serializable;

public interface GameEvent extends Serializable {
    void apply(Player player, Game game);
}
