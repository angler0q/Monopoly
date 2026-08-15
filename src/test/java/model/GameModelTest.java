package model;

import logic.model.Game;
import logic.model.Player;
import logic.tiles.Property;
import logic.tiles.Tile;
import org.junit.jupiter.api.Test;
import patterns.mvp.model.GameModel;
import patterns.observer.GameObserver;
import patterns.state.WaitingForRollState;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameModelTest {

    @Test
    void shouldCreateGameModelFromNames() {
        GameModel model = new GameModel(List.of("A", "B"));

        assertEquals(2, model.getPlayers().size());
    }

    @Test
    void shouldSetGame() {
        Game game = new Game(List.of("A"));
        GameModel model = new GameModel(game);

        Game newGame = new Game(List.of("B"));
        model.setGame(newGame);

        assertEquals("B", model.getPlayers().get(0).getName());
    }

    @Test
    void shouldReturnCurrentPlayer() {
        GameModel model = new GameModel(List.of("A", "B"));

        assertNotNull(model.getCurrentPlayer());
    }

    @Test
    void shouldRollDice() {
        GameModel model = new GameModel(List.of("A"));

        int result = model.rollDice();

        assertTrue(result >= 2 && result <= 12);
    }

    @Test
    void shouldReturnDiceValues() {
        GameModel model = new GameModel(List.of("A"));

        model.rollDice();

        assertTrue(model.getDice1() >= 1 && model.getDice1() <= 6);
        assertTrue(model.getDice2() >= 1 && model.getDice2() <= 6);
    }

    @Test
    void shouldSetAndGetLastMessage() {
        GameModel model = new GameModel(List.of("A"));

        model.setLastMessage("Hello");

        assertEquals("Hello", model.getLastMessage());
    }

    @Test
    void shouldChangeTurnState() {
        GameModel model = new GameModel(List.of("A"));

        WaitingForRollState state = new WaitingForRollState();
        model.setTurnState(state);

        assertEquals(state, model.getTurnState());
    }

    @Test
    void shouldNotifyObserver() {
        GameModel model = new GameModel(List.of("A"));

        final boolean[] called = {false};

        GameObserver observer = () -> called[0] = true;

        model.addObserver(observer);
        model.setLastMessage("test");

        assertTrue(called[0]);
    }

    @Test
    void shouldRemoveObserver() {
        GameModel model = new GameModel(List.of("A"));

        final boolean[] called = {false};

        GameObserver observer = () -> called[0] = true;

        model.addObserver(observer);
        model.removeObserver(observer);

        model.setLastMessage("test");

        assertFalse(called[0]);
    }

    @Test
    void shouldGetPreviousPlayer() {
        GameModel model = new GameModel(List.of("A", "B"));

        Player prev = model.getPreviousPlayer();

        assertNotNull(prev);
    }

    @Test
    void shouldGetCurrentPlayerTile() {
        GameModel model = new GameModel(List.of("A"));

        Tile tile = model.getCurrentPlayerTile();

        assertNotNull(tile);
    }

    @Test
    void shouldReturnNullIfNotProperty() {
        GameModel model = new GameModel(List.of("A"));

        assertNull(model.getCurrentPlayerProperty());
    }

    @Test
    void shouldCheckCanBuyProperty() {
        GameModel model = new GameModel(List.of("A"));

        // просто проверка что не падает
        model.canCurrentPlayerBuyCurrentProperty();
    }
}