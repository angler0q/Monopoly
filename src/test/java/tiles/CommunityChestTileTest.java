package tiles;

import logic.model.Game;
import logic.model.Player;
import logic.tiles.CommunityChestTile;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class CommunityChestTileTest {
    @Test
    void shouldNotCrash() {
        Player p = new Player("A", 1000, 0, "red");
        Game game = new Game(List.of("A", "B"));

        CommunityChestTile tile = new CommunityChestTile("Chest", new ArrayList<>());

        assertDoesNotThrow(() -> tile.onLand(p, game));
    }
}
