package logic.tiles;

import logic.cards.CommunityChestCard;
import logic.model.Game;
import logic.model.Player;

import java.util.List;
import java.util.Random;

/**
 * Represents a community chest tile.
 * When a player lands on this tile, a random community chest card is drawn and applied.
 */
public class CommunityChestTile extends Tile {

    private final List<CommunityChestCard> cards;
    private final Random random = new Random();

    /**
     * Creates a new community chest tile.
     *
     * @param name tile name
     * @param cards list of community chest cards
     */
    public CommunityChestTile(String name, List<CommunityChestCard> cards) {
        super(name);
        this.cards = cards;
    }

    /**
     * Applies a random community chest card effect to the player.
     *
     * @param player player who landed on the tile
     * @param game current game instance
     */
    @Override
    public void onLand(Player player, Game game) {
        if (cards.isEmpty()) {
            return;
        }

        CommunityChestCard card = cards.get(random.nextInt(cards.size()));
        System.out.println("Community Chest: " + card.getDescription());
        card.apply(player, game);
    }
}
