package com.tg04.alienfreeway.model.game.units;

public class Player extends Unit {
    private int energy;

    public Player(int x, int y) {
        super(x, y);
        this.energy = 10;
    }

    public void decreaseEnergy() {
        this.energy--;
    }

    public int getEnergy() {
        return energy;
    }
}