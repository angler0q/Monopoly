package logic.tiles;

import logic.model.Game;
import logic.model.Player;

import java.io.Serializable;

/**
 * Represents a generic tile on the game board.
 * Every tile has a name and can react when a player lands on it.
 */
public abstract class Tile implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;

    /**
     * Creates a tile with the given name.
     *
     * @param name tile name
     */
    public Tile(String name){
        this.name = name;
    }

    /**
     * Returns the name of the tile.
     *
     * @return tile name
     */
    public String getTile(){
        return name;
    }

    /**
     * Handles the action when a player lands on the tile.
     *
     * @param player player who landed on the tile
     * @param game current game instance
     */
    public void onLand(Player player, Game game){
        System.out.println(player.getName() + " landed on " + name);
    }
}