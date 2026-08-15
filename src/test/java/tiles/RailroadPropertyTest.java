package tiles;

import logic.model.Player;
import logic.tiles.RailroadProperty;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RailroadPropertyTest {

    @Test
    void shouldChargeRent() {
        Player owner = new Player("Owner", 1000, 0, "red");
        Player visitor = new Player("Visitor", 1000, 0, "blue");

        RailroadProperty r = new RailroadProperty("Rail", 200, 50);
        r.setOwner(owner);

        r.onLand(visitor, null);

        assertTrue(visitor.getMoney() < 1000);
        assertTrue(owner.getMoney() > 1000);
    }
}