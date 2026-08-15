package model;

import logic.model.Bank;
import logic.model.Player;
import org.junit.jupiter.api.Test;
import logic.tiles.Property;

import static org.junit.jupiter.api.Assertions.*;

class BankTest {

    @Test
    void shouldGiveMoney() {
        Player p = new Player("John", 1000, 0, "red");
        Bank bank = new Bank();

        bank.giveMoney(p, 200);

        assertEquals(1200, p.getMoney());
    }

    @Test
    void shouldTakeMoney() {
        Player p = new Player("John", 1000, 0, "red");
        Bank bank = new Bank();

        bank.takeMoney(p, 300);

        assertEquals(700, p.getMoney());
    }

    @Test
    void shouldSellProperty() {
        Player p = new Player("John", 1000, 0, "red");
        Property prop = new Property("Test", 200, 50);

        Bank bank = new Bank();
        bank.sellProperty(p, prop);

        assertEquals(p, prop.getOwner());
    }
}