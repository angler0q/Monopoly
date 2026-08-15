package model;

import logic.model.Player;
import org.junit.jupiter.api.Test;
import logic.tiles.Property;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {

    @Test
    void shouldMove() {
        Player p = new Player("John", 1000, 0, "red");

        p.move(4);

        assertEquals(4, p.getPosition());
    }

    @Test
    void shouldPayAndReceiveMoney() {
        Player p = new Player("John", 1000, 0, "red");

        p.pay(200);
        p.receive(100);

        assertEquals(900, p.getMoney());
    }

    @Test
    void shouldDetectBankrupt() {
        Player p = new Player("John", 100, 0, "red");

        p.pay(200);

        assertTrue(p.isBankrupt());
    }

    @Test
    void shouldBuyProperty() {
        Player p = new Player("John", 1000, 0, "red");
        Property prop = new Property("Test", 200, 50);

        p.buyProperty(prop);

        assertEquals(p, prop.getOwner());
        assertEquals(800, p.getMoney());
        assertTrue(p.getOwnedProperties().contains(prop));
        assertEquals(1, prop.getStars()); // важно!
    }

    @Test
    void shouldNotBuyIfAlreadyOwned() {
        Player p1 = new Player("A", 1000, 0, "red");
        Player p2 = new Player("B", 1000, 0, "blue");

        Property prop = new Property("Test", 200, 50);

        p1.buyProperty(prop);
        p2.buyProperty(prop);

        assertEquals(p1, prop.getOwner());
    }

    @Test
    void shouldGoToJail() {
        Player p = new Player("John", 1000, 0, "red");

        p.goToJail();

        assertTrue(p.isInJail());
    }

    @Test
    void shouldReleaseFromJail() {
        Player p = new Player("John", 1000, 0, "red");

        p.goToJail();
        p.releaseFromJail();

        assertFalse(p.isInJail());
    }
}