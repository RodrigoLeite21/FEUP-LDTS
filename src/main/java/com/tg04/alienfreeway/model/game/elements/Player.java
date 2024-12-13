package com.tg04.alienfreeway.model.game.units;

public class Player extends Unit {

    private int health;

    public Player(int x, int y) {
        super(x, y);
        this.health = 10;
    }

    public void decreaseHealth() {
        this.health--;
    }

    public int getHealth() {
        return this.health;
    }
}