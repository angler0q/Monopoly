package tiles;

import logic.model.Player;
import logic.tiles.Property;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PropertyTest {

    @Test
    void shouldBeNotOwnedAtStart() {
        Property property = new Property("Test", 200, 50);

        assertFalse(property.isOwned());
        assertNull(property.getOwner());
    }

    @Test
    void shouldBeOwnedAfterSettingOwner() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 1000, 0, "red");

        property.setOwner(owner);

        assertTrue(property.isOwned());
        assertEquals(owner, property.getOwner());
    }

    @Test
    void shouldReturnFalseForCanUpgradeWithoutOwner() {
        Property property = new Property("Test", 200, 50);

        assertFalse(property.canUpgrade());
    }

    @Test
    void shouldReturnTrueForCanUpgradeWithOwner() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 1000, 0, "red");

        property.setOwner(owner);

        assertTrue(property.canUpgrade());
    }

    @Test
    void shouldSetOneStarWhenBought() {
        Property property = new Property("Test", 200, 50);

        property.onBought();

        assertEquals(1, property.getStars());
        assertFalse(property.hasSpecialStar());
    }

    @Test
    void shouldReturnFalseUpgradeWhenPlayerIsNull() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 1000, 0, "red");

        property.setOwner(owner);

        assertFalse(property.upgrade(null));
    }

    @Test
    void shouldReturnFalseUpgradeWhenOwnerIsNull() {
        Property property = new Property("Test", 200, 50);
        Player player = new Player("Player", 1000, 0, "red");

        assertFalse(property.upgrade(player));
    }

    @Test
    void shouldReturnFalseUpgradeWhenPlayerIsNotOwner() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 1000, 0, "red");
        Player other = new Player("Other", 1000, 0, "blue");

        property.setOwner(owner);

        assertFalse(property.upgrade(other));
    }

    @Test
    void shouldReturnFalseUpgradeWhenPlayerHasNotEnoughMoney() {
        Property property = new Property("Test", 200, 50, 500);
        Player owner = new Player("Owner", 100, 0, "red");

        property.setOwner(owner);

        assertFalse(property.upgrade(owner));
    }

    @Test
    void shouldUpgradeFromOneToTwoStars() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 5000, 0, "red");

        property.setOwner(owner);
        property.onBought(); // stars = 1

        boolean result = property.upgrade(owner);

        assertTrue(result);
        assertEquals(2, property.getStars());
        assertFalse(property.hasSpecialStar());
    }

    @Test
    void shouldUpgradeToThreeStars() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 5000, 0, "red");

        property.setOwner(owner);
        property.onBought(); // 1
        property.upgrade(owner); // 2
        property.upgrade(owner); // 3

        assertEquals(3, property.getStars());
        assertFalse(property.hasSpecialStar());
    }

    @Test
    void shouldUpgradeToFourStars() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 5000, 0, "red");

        property.setOwner(owner);
        property.onBought(); // 1
        property.upgrade(owner); // 2
        property.upgrade(owner); // 3
        property.upgrade(owner); // 4

        assertEquals(4, property.getStars());
        assertFalse(property.hasSpecialStar());
    }

    @Test
    void shouldReachFiveStarsAfterLastUpgrade() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 10000, 0, "red");

        property.setOwner(owner);
        property.onBought();       // 1
        property.upgrade(owner);   // 2
        property.upgrade(owner);   // 3
        property.upgrade(owner);   // 4
        property.upgrade(owner);   // 5

        assertEquals(5, property.getStars());
    }

    @Test
    void shouldReturnBaseRentByDefault() {
        Property property = new Property("Test", 200, 50);

        assertEquals(50, property.getCurrentRent());
    }

    @Test
    void shouldReturnBaseRentForOneStar() {
        Property property = new Property("Test", 200, 50);

        property.onBought();

        assertEquals(50, property.getCurrentRent());
    }

    @Test
    void shouldReturnDoubleRentForTwoStars() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 5000, 0, "red");

        property.setOwner(owner);
        property.onBought();       // 1
        property.upgrade(owner);   // 2

        assertEquals(100, property.getCurrentRent());
    }

    @Test
    void shouldReturnTripleRentForThreeStars() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 5000, 0, "red");

        property.setOwner(owner);
        property.onBought();       // 1
        property.upgrade(owner);   // 2
        property.upgrade(owner);   // 3

        assertEquals(150, property.getCurrentRent());
    }

    @Test
    void shouldReturnQuadrupleRentForFourStars() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 5000, 0, "red");

        property.setOwner(owner);
        property.onBought();       // 1
        property.upgrade(owner);   // 2
        property.upgrade(owner);   // 3
        property.upgrade(owner);   // 4

        assertEquals(200, property.getCurrentRent());
    }

    @Test
    void shouldReturnBaseRentForFiveStarsWithCurrentLogic() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 10000, 0, "red");

        property.setOwner(owner);
        property.onBought();
        property.upgrade(owner);
        property.upgrade(owner);
        property.upgrade(owner);
        property.upgrade(owner);

        assertEquals(50, property.getCurrentRent());
    }

    @Test
    void shouldReturnNoStarsLabel() {
        Property property = new Property("Test", 200, 50);

        assertEquals("No stars", property.getUpgradeLabel());
    }

    @Test
    void shouldReturnOneStarLabel() {
        Property property = new Property("Test", 200, 50);

        property.onBought();

        assertEquals("1 stars", property.getUpgradeLabel());
    }

    @Test
    void shouldReturnTwoStarsLabel() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 5000, 0, "red");

        property.setOwner(owner);
        property.onBought();
        property.upgrade(owner);

        assertEquals("2 stars", property.getUpgradeLabel());
    }

    @Test
    void shouldReturnThreeStarsLabel() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 5000, 0, "red");

        property.setOwner(owner);
        property.onBought();
        property.upgrade(owner);
        property.upgrade(owner);

        assertEquals("3 stars", property.getUpgradeLabel());
    }

    @Test
    void shouldReturnFourStarsLabel() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 5000, 0, "red");

        property.setOwner(owner);
        property.onBought();
        property.upgrade(owner);
        property.upgrade(owner);
        property.upgrade(owner);

        assertEquals("4 stars", property.getUpgradeLabel());
    }

    @Test
    void shouldReturnSpecialStarLabel() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 10000, 0, "red");

        property.setOwner(owner);
        property.onBought();
        property.upgrade(owner);
        property.upgrade(owner);
        property.upgrade(owner);
        property.upgrade(owner);

        assertEquals("Special Star", property.getUpgradeLabel());
    }

    @Test
    void shouldNotChargeRentIfOwnerIsNull() {
        Property property = new Property("Test", 200, 50);
        Player visitor = new Player("Visitor", 1000, 0, "red");

        property.onLand(visitor, null);

        assertEquals(1000, visitor.getMoney());
    }

    @Test
    void shouldNotChargeRentToOwner() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 1000, 0, "red");

        property.setOwner(owner);

        property.onLand(owner, null);

        assertEquals(1000, owner.getMoney());
    }

    @Test
    void shouldChargeBaseRentToVisitor() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 1000, 0, "red");
        Player visitor = new Player("Visitor", 1000, 0, "blue");

        property.setOwner(owner);
        property.onBought(); // 1 star => base rent

        property.onLand(visitor, null);

        assertEquals(950, visitor.getMoney());
        assertEquals(1050, owner.getMoney());
    }

    @Test
    void shouldChargeBaseRentToVisitorAfterSpecialUpgrade() {
        Property property = new Property("Test", 200, 50);
        Player owner = new Player("Owner", 10000, 0, "red");
        Player visitor = new Player("Visitor", 1000, 0, "blue");

        property.setOwner(owner);
        property.onBought();
        property.upgrade(owner);
        property.upgrade(owner);
        property.upgrade(owner);
        property.upgrade(owner);

        property.onLand(visitor, null);

        assertEquals(950, visitor.getMoney());
        assertEquals(9650, owner.getMoney());
    }
}