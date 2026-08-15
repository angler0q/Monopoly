package logic.tiles;

import logic.cards.ChanceCard;
import logic.model.Game;
import logic.model.Player;

import java.util.List;
import java.util.Random;

public class ChanceTile extends Tile {
    private final List<ChanceCard> cards;
    private final Random random = new Random();

    public ChanceTile(String name, List<ChanceCard> cards) {
        super(name);
        this.cards = cards;
    }

    @Override
    public void onLand(Player player, Game game) {
        if (cards.isEmpty()) {
            return;
        }

        ChanceCard card = cards.get(random.nextInt(cards.size()));
        System.out.println("Community Chest: " + card.getDescription());
        card.apply(player, game);
    }
}
