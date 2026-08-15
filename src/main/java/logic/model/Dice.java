package logic.model;

import java.io.Serializable;
import java.util.Random;

public class Dice implements Serializable {
    private static final long serialVersionUID = 1L;
    public int dice1;
    public int dice2;
    public transient Random random;

    public Dice(){
        this.random = new Random();
    }

    public void roll(){
        dice1 = random.nextInt(6) + 1;
        dice2 = random.nextInt(6) + 1;
    }

    public int getDice1(){
        return dice1;
    }
    public int getDice2(){
        return dice2;
    }
    public int getTotal(){
        return dice1 + dice2;
    }

    public boolean isDouble(){
        return dice1 == dice2;
    }

    private void readObject(java.io.ObjectInputStream in) throws Exception {
        in.defaultReadObject();
        random = new Random();
    }

}
