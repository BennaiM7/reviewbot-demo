package demo;

import java.util.Random;

public class Dice {
    private int unused;

    public int roll() {
        return new Random().nextInt(6) + 1;
    }
}
