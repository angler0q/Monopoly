package logic.trade;

import logic.model.Player;
import logic.tiles.Property;
import logic.tiles.Tile;

import java.util.logging.Logger;

public class TradeService {

    private static final Logger LOGGER = Logger.getLogger(TradeService.class.getName());

    public static void execute(Trade t) {
        if (t == null) return;

        LOGGER.info("Trade started: " + t.getFrom() + " -> " + t.getTo() + " type=" + t.getType());

        if (t.getType() == TradeType.TILE_FOR_TILE) {
            swap(t.getTileFrom(), t.getTileTo());
        } else {
            buy(t.getFrom(), t.getTo(), t.getTileTo(), t.getMoney());
        }

        LOGGER.info("Trade finished");
    }

    private static void swap(Tile a, Tile b) {
        if (!(a instanceof Property) || !(b instanceof Property)) {
            LOGGER.warning("Swap failed: tiles are not properties");
            return;
        }

        Property p1 = (Property) a;
        Property p2 = (Property) b;

        Player ownerA = p1.getOwner();
        Player ownerB = p2.getOwner();

        if (ownerA == null || ownerB == null) {
            LOGGER.warning("Swap failed: one of properties has no owner");
            return;
        }


        p1.setOwner(ownerB);
        p2.setOwner(ownerA);


        ownerA.removeProperty(p1);
        ownerB.removeProperty(p2);

        ownerA.getOwnedProperties().add(p2);
        ownerB.getOwnedProperties().add(p1);

        LOGGER.info(ownerA + " swapped property with " + ownerB);
    }

    private static void buy(Player buyer, Player seller, Tile tile, int money) {
        if (!(tile instanceof Property)) {
            LOGGER.warning("Buy failed: tile is not property");
            return;
        }

        Property p = (Property) tile;

        if (p.getOwner() != seller) {
            LOGGER.warning("Buy failed: seller is not owner");
            return;
        }

        if (buyer.getMoney() < money) {
            LOGGER.warning("Buy failed: not enough money");
            return;
        }


        buyer.pay(money);
        seller.receive(money);


        p.setOwner(buyer);

        seller.removeProperty(p);
        buyer.getOwnedProperties().add(p);

        LOGGER.info(buyer + " bought property from " + seller + " for " + money);
    }
}