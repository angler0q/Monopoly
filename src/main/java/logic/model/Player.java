package logic.model;

import logic.tiles.Property;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a player in the Monopoly game.
 * A player has money, position, owned properties, and jail status.
 */
public class Player implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private int money;
    private int position;
    private List<Property> ownedProperties;
    private boolean inJail;
    private String color;

    /**
     * Creates a player with the given name, amount of money, and board position.
     *
     * @param name player name
     * @param money starting money
     * @param position starting position on the board
     */
    public Player(String name, int money, int position, String color){
        this.name = name;
        this.money = money;
        this.color = color;
        this.position = position;
        this.ownedProperties = new ArrayList<>();
        this.inJail = false;
    }

    /**
     * Moves the player forward by the given number of steps.
     *
     * @param steps number of tiles to move
     */
    public void move(int steps){
        position = position + steps;
    }

    /**
     * Reduces the player's money by the given amount.
     *
     * @param amount amount to pay
     */
    public void pay(int amount){
        money -= amount;
    }

    public String getColor() {
        return color;
    }

    @Override
    public String toString() {
        return name;
    }

    /**
     * Adds the given amount of money to the player.
     *
     * @param amount amount to receive
     */
    public void receive(int amount){
        money += amount;
    }

    /**
     * Checks whether the player is bankrupt.
     *
     * @return true if the player's money is below zero
     */
    public boolean isBankrupt() {
        return money < 0;
    }

    public int getPosition(){
        return position;
    }

    public String getName() {
        return name;
    }

    public int getMoney() {
        return money;
    }

    /**
     * Buys the given property if it has no owner and the player has enough money.
     *
     * @param property property to buy
     */
    public void buyProperty(Property property) {
        if (property.getOwner() == null && money >= property.getPrice()) {
            pay(property.getPrice());
            property.setOwner(this);
            property.onBought();
            ownedProperties.add(property);
        }
    }

    /**
     * Removes a property from the player's ownership list.
     *
     * @param property property to remove
     */
    public void removeProperty(Property property){
        ownedProperties.remove(property);
    }

    /**
     * Sends the player to jail.
     */
    public void goToJail(){
        inJail = true;
    }

    /**
     * Releases the player from jail.
     */
    public void releaseFromJail(){
        inJail = false;
    }

    public boolean isInJail(){
        return inJail;
    }

    public void setPosition(int position){
        this.position = position;
    }

    public List<Property> getOwnedProperties(){
        return ownedProperties;
    }
}