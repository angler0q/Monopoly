package logic.tiles;

import logic.model.Game;
import logic.model.Player;

import java.io.Serializable;

/**
 * Represents a buyable property tile in the game.
 * A property can have an owner, stars, and upgraded rent.
 */
public class Property extends Tile implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int price;
    private final int baseRent;
    private final int upgradeCost;

    private Player owner;
    private int stars;
    private boolean specialStar;

    private static final int MAX_STARS = 5;
    private static final int SPECIAL_STAR_RENT_MULTIPLIER = 2;

    /**
     * Creates a property with a default upgrade cost equal to half of its price.
     *
     * @param name tile name
     * @param price purchase price
     * @param baseRent base rent without upgrades
     */
    public Property(String name, int price, int baseRent) {
        this(name, price, baseRent, price / 2);
    }

    /**
     * Creates a property with a custom upgrade cost.
     *
     * @param name tile name
     * @param price purchase price
     * @param baseRent base rent without upgrades
     * @param upgradeCost cost of one upgrade
     */
    public Property(String name, int price, int baseRent, int upgradeCost) {
        super(name);
        this.price = price;
        this.baseRent = baseRent;
        this.upgradeCost = upgradeCost;
        this.owner = null;
        this.stars = 0;
        this.specialStar = false;
    }

    public int getPrice() {
        return price;
    }

    public int getBaseRent() {
        return baseRent;
    }

    public int getUpgradeCost() {
        return upgradeCost;
    }

    public Player getOwner() {
        return owner;
    }

    public void setOwner(Player owner) {
        this.owner = owner;
    }

    public int getStars() {
        return stars;
    }

    public boolean hasSpecialStar() {
        return specialStar;
    }

    public boolean isOwned() {
        return owner != null;
    }

    /**
     * Checks whether this property can still be upgraded.
     *
     * @return true if the property has an owner and is not yet a special star
     */
    public boolean canUpgrade() {
        return owner != null && !specialStar;
    }

    /**
     * Updates the property state after purchase.
     * A bought property starts with one star.
     */
    public void onBought() {
        this.stars = 1;
        this.specialStar = false;
    }

    /**
     * Checks whether the maximum normal upgrade level has been reached.
     *
     * @return true if the number of stars is at least the maximum value
     */
    public boolean isMaxUpgradeReached() {
        return stars >= MAX_STARS;
    }

    /**
     * Upgrades the property if the given player is the owner
     * and has enough money to pay the upgrade cost.
     *
     * @param player player attempting the upgrade
     * @return true if the upgrade was successful, otherwise false
     */
    public boolean upgrade(Player player) {
        if (owner != player) return false;
        if (stars >= MAX_STARS) return false;

        int cost = getUpgradeCost();

        if (player.getMoney() < cost) return false;

        player.pay(cost);
        stars++;

        return true;
    }

    /**
     * Calculates the current rent based on the upgrade level.
     *
     * @return current rent value for this property
     */
    public int getCurrentRent() {
        if (specialStar) {
            return baseRent * 6;
        }

        return switch (stars) {
            case 1 -> baseRent;
            case 2 -> baseRent * 2;
            case 3 -> baseRent * 3;
            case 4 -> baseRent * 4;
            default -> baseRent;
        };
    }

    /**
     * Handles the action when a player lands on this property.
     * If the property belongs to another player, rent is paid.
     *
     * @param player player who landed on the tile
     * @param game current game instance
     */
    @Override
    public void onLand(Player player, Game game) {
        super.onLand(player, game);
        if (player == null) {
            return;
        }
        if (owner == null) {
            return;
        }
        if (owner == player) {
            return;
        }
        int rentToPay = getCurrentRent();
        player.pay(rentToPay);
        owner.receive(rentToPay);
        System.out.println(player.getName() + " paid $" + rentToPay + " rent to " + owner.getName() + " for " + getTile());
    }

    /**
     * Returns a text label describing the current upgrade state.
     *
     * @return upgrade label for display in the UI
     */
    public String getUpgradeLabel() {
        if (stars <= 0) {
            return "No stars";
        }
        if (stars < MAX_STARS) {
            return stars + " stars";
        }
        return "Special Star";
    }

    @Override
    public String toString() {
        return getTile();
    }
}