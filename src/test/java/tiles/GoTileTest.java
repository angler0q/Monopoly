package tiles;

import logic.model.Player;
import logic.tiles.GoTile;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GoTileTest {

    @Test
    void shouldNotChangeMoney() {
        Player p = new Player("A", 1000, 0, "red");

        GoTile go = new GoTile("GO");

        go.onLand(p, null);

        assertEquals(1000, p.getMoney());
    }
}