package model;

import logic.model.Board;
import logic.model.Game;
import logic.model.Player;
import org.junit.jupiter.api.Test;
import logic.tiles.Tile;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    @Test
    void shouldReturnTile() {
        Tile tile = new Tile("Test") {
            @Override
            public void onLand(Player player, Game game) {}
        };

        Board<Tile> board = new Board<>(List.of(tile));

        assertEquals(tile, board.getTile(0));
    }

    @Test
    void shouldReturnSize() {
        Tile t1 = new Tile("A") {
            public void onLand(Player p, Game g) {}
        };
        Tile t2 = new Tile("B") {
            public void onLand(Player p, Game g) {}
        };

        Board<Tile> board = new Board<>(List.of(t1, t2));

        assertEquals(2, board.getSize());
    }
}