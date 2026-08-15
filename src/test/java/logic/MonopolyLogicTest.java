package logic;

import logic.event.MoneyEvent;
import logic.model.Player;
import org.junit.jupiter.api.Test;
import logic.tiles.Property;

import static org.junit.jupiter.api.Assertions.*;

public class MonopolyLogicTest {

    @Test
    void buyProperty_shouldSetOwnerAndDecreaseMoney() {
        Player player = new Player("Alice", 1000, 0, "red");
        Property property = new Property("Park Lane", 200, 50);

        player.buyProperty(property);

        assertEquals(800, player.getMoney());
        assertEquals(player, property.getOwner());
        assertTrue(player.getOwnedProperties().contains(property));
    }

    @Test
    void buyProperty_shouldNotBuyWhenNotEnoughMoney() {
        Player player = new Player("Bob", 100, 0, "red");
        Property property = new Property("Boardwalk", 200, 50);

        player.buyProperty(property);

        assertEquals(100, player.getMoney());
        assertNull(property.getOwner());
        assertFalse(player.getOwnedProperties().contains(property));
    }

    @Test
    void upgrade_shouldIncreaseStarsAndDecreaseMoney() {
        Player player = new Player("Charlie", 1000, 0, "red");
        Property property = new Property("Fleet Street", 200, 40, 100);

        player.buyProperty(property);
        property.onBought();

        boolean upgraded = property.upgrade(player);

        assertTrue(upgraded);
        assertEquals(700, player.getMoney());
        assertEquals(2, property.getStars());
        assertFalse(property.hasSpecialStar());
    }

    @Test
    void onLand_shouldTransferRentToOwner() {
        Player owner = new Player("Owner", 1000, 0, "red");
        Player visitor = new Player("Visitor", 1000, 0, "blue");
        Property property = new Property("Oxford Street", 150, 50);

        owner.buyProperty(property);   // 1000 - 150 = 850
        property.onBought();

        property.onLand(visitor, null); // visitor pays 50 rent

        assertEquals(900, owner.getMoney()); // 850 + 50
        assertEquals(950, visitor.getMoney());
    }

    @Test
    void moneyEvent_withNegativeAmount_shouldTakeMoneyFromPlayer() {
        Player player = new Player("David", 500, 0, "red");
        MoneyEvent event = new MoneyEvent(-150);

        event.apply(player, null);

        assertEquals(350, player.getMoney());
    }
}