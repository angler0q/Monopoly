package model;

import logic.model.Dice;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiceTest {

    @Test
    void shouldRollDice() {
        Dice dice = new Dice();

        dice.roll();

        assertTrue(dice.getDice1() >= 1 && dice.getDice1() <= 6);
        assertTrue(dice.getDice2() >= 1 && dice.getDice2() <= 6);
    }

    @Test
    void shouldCalculateTotal() {
        Dice dice = new Dice();

        dice.dice1 = 2;
        dice.dice2 = 5;

        assertEquals(7, dice.getTotal());
    }

    @Test
    void shouldDetectDouble() {
        Dice dice = new Dice();

        dice.dice1 = 3;
        dice.dice2 = 3;

        assertTrue(dice.isDouble());
    }
}