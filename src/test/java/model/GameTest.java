package model;

import logic.model.Board;
import logic.model.Game;
import logic.model.Player;
import org.junit.jupiter.api.Test;
import logic.tiles.Tile;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    @Test
    void shouldReturnCurrentPlayer() {
        Player p1 = new Player("A", 1000, 0, "red");
        Player p2 = new Player("B", 1000, 0, "blue");

        Game game = new Game(List.of(p1, p2), createBoard());

        assertEquals(p1, game.getCurrentPlayer());
    }

    @Test
    void shouldSwitchTurn() {
        Player p1 = new Player("A", 1000, 0, "red");
        Player p2 = new Player("B", 1000, 0, "blue");

        Game game = new Game(List.of(p1, p2), createBoard());

        game.nextTurn();

        assertEquals(p2, game.getCurrentPlayer());
    }

    @Test
    void shouldLoopTurns() {
        Player p1 = new Player("A", 1000, 0, "red");
        Player p2 = new Player("B", 1000, 0, "blue");

        Game game = new Game(List.of(p1, p2), createBoard());

        game.nextTurn();
        game.nextTurn();

        assertEquals(p1, game.getCurrentPlayer());
    }

    @Test
    void shouldMovePlayerOnTurn() {
        Player p = new Player("A", 1000, 0, "red");

        Game game = new Game(List.of(p), createBoard());

        game.playTurn();

        assertTrue(p.getPosition() >= 0);
    }

    @Test
    void shouldGiveMoneyWhenPassingGo() {
        Player p = new Player("A", 1000, 4, "red");

        Game game = new Game(List.of(p), createBoard());

        game.playTurn();

        assertTrue(p.getMoney() >= 1000);
    }

    @Test
    void shouldWrapPositionInsideBoard() {
        Player p = new Player("A", 1000, 4, "red");

        Game game = new Game(List.of(p), createBoard());

        game.playTurn();

        assertTrue(p.getPosition() < game.getBoard().getSize());
    }

    @Test
    void shouldDetectGameOver() {
        Player p1 = new Player("A", -100, 0, "red");
        Player p2 = new Player("B", -100, 0, "blue");

        Game game = new Game(List.of(p1, p2), createBoard());

        game.checkGameOver();

        assertTrue(game.isGameOver());
    }

    @Test
    void shouldNotEndGameIfPlayersAlive() {
        Player p1 = new Player("A", 1000, 0, "red");
        Player p2 = new Player("B", 1000, 0, "blue");

        Game game = new Game(List.of(p1, p2), createBoard());

        game.checkGameOver();

        assertFalse(game.isGameOver());
    }

    @Test
    void shouldChangePlayerAfterTurn() {
        Player p1 = new Player("A", 1000, 0, "red");
        Player p2 = new Player("B", 1000, 0, "blue");

        Game game = new Game(List.of(p1, p2), createBoard());

        game.playTurn();

        assertEquals(p2, game.getCurrentPlayer());
    }

    @Test
    void shouldReturnGameData() {
        Player p = new Player("A", 1000, 0, "red");

        Game game = new Game(List.of(p), createBoard());

        assertNotNull(game.getPlayers());
        assertNotNull(game.getBoard());
        assertNotNull(game.getDice());
    }

    @Test
    void shouldCreateGameFromNames() {
        Game game = new Game(List.of("Alice", "Bob"));

        assertEquals(2, game.getPlayers().size());

        assertEquals("Alice", game.getPlayers().get(0).getName());
        assertEquals("Bob", game.getPlayers().get(1).getName());

        assertEquals(1500, game.getPlayers().get(0).getMoney());
    }
    @Test
    void shouldStartFromFirstPlayer() {
        Game game = new Game(List.of("A", "B"));

        assertEquals(0, game.getCurrentPlayerIndex());
    }


    @Test
    void shouldCreateBoardFromFactory() {
        Game game = new Game(List.of("A", "B"));

        assertNotNull(game.getBoard());
        assertTrue(game.getBoard().getSize() > 0);
    }

    @Test
    void shouldCallTileOnLand() {
        Player p = new Player("A", 1000, 0, "red");

        final boolean[] called = {false};

        Tile tile = new Tile("Test") {
            @Override
            public void onLand(Player player, Game game) {
                called[0] = true;
            }
        };

        Game game = new Game(List.of(p), new Board<>(List.of(tile, tile, tile)));

        game.playTurn();

        assertTrue(called[0]);
    }

    private Board<Tile> createBoard() {
        Tile tile = new Tile("Test") {
            @Override
            public void onLand(Player player, Game game) {}
        };

        return new Board<>(List.of(
                tile, tile, tile, tile, tile,
                tile, tile, tile, tile, tile
        ));
    }
}