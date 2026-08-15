package trade;

import logic.model.Player;
import logic.tiles.Property;
import logic.trade.Trade;
import logic.trade.TradeService;
import logic.trade.TradeType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TradeServiceTest {

    @Test
    void shouldSwapProperties() {
        Player p1 = new Player("A", 1000, 0, "red");
        Player p2 = new Player("B", 1000, 0, "blue");

        Property prop1 = new Property("P1", 100, 50);
        Property prop2 = new Property("P2", 100, 50);

        prop1.setOwner(p1);
        prop2.setOwner(p2);

        p1.getOwnedProperties().add(prop1);
        p2.getOwnedProperties().add(prop2);

        Trade trade = new Trade(p1, p2, TradeType.TILE_FOR_TILE);
        trade.setTileFrom(prop1);
        trade.setTileTo(prop2);

        TradeService.execute(trade);

        assertEquals(p2, prop1.getOwner());
        assertEquals(p1, prop2.getOwner());

        assertTrue(p1.getOwnedProperties().contains(prop2));
        assertTrue(p2.getOwnedProperties().contains(prop1));
    }

    @Test
    void shouldBuyProperty() {
        Player buyer = new Player("Buyer", 1000, 0, "red");
        Player seller = new Player("Seller", 1000, 0, "blue");

        Property prop = new Property("P", 200, 50);
        prop.setOwner(seller);
        seller.getOwnedProperties().add(prop);

        Trade trade = new Trade(buyer, seller, TradeType.MONEY_FOR_TILE);
        trade.setTileTo(prop);
        trade.setMoney(200);

        TradeService.execute(trade);

        assertEquals(buyer, prop.getOwner());
        assertEquals(800, buyer.getMoney());
        assertEquals(1200, seller.getMoney());

        assertTrue(buyer.getOwnedProperties().contains(prop));
        assertFalse(seller.getOwnedProperties().contains(prop));
    }

    @Test
    void shouldNotBuyIfNotEnoughMoney() {
        Player buyer = new Player("Buyer", 100, 0, "red");
        Player seller = new Player("Seller", 1000, 0, "blue");

        Property prop = new Property("P", 200, 50);
        prop.setOwner(seller);
        seller.getOwnedProperties().add(prop);

        Trade trade = new Trade(buyer, seller, TradeType.MONEY_FOR_TILE);
        trade.setTileTo(prop);
        trade.setMoney(200);

        TradeService.execute(trade);

        assertEquals(seller, prop.getOwner());
        assertEquals(100, buyer.getMoney());
    }
}