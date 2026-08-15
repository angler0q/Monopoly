package tiles;

import logic.model.Game;
import logic.model.Player;
import logic.tiles.GoToJailTile;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.Assert.assertNotEquals;

public class ChanceTileTest {
    @Test
    void shouldSendPlayerToJail() {
        Player p = new Player("A", 1000, 5, "red");
        Game game = new Game(List.of("A", "B"));

        GoToJailTile tile = new GoToJailTile("Go To Jail");

        tile.onLand(p, game);

        assertNotEquals(5, p.getPosition());
    }
}
