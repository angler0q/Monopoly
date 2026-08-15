package tiles;

import logic.model.Game;
import logic.model.Player;
import logic.tiles.FreeParkingTile;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class FreeParkingTileTest {
    @Test
    void shouldDoNothing() {
        Player p = new Player("A", 1000, 0, "red");
        Game game = new Game(List.of("A", "B"));

        FreeParkingTile tile = new FreeParkingTile("Free");

        int before = p.getMoney();

        tile.onLand(p, game);

        assertEquals(before, p.getMoney());
    }
}
