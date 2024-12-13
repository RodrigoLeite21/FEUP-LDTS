package com.tg04.alienfreeway.model.game.elements;

public class Player extends Element {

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