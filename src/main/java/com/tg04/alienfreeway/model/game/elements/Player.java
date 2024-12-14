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
    
    public void decreaseHealth(int x) {
        this.health -= x;
    }

    public int getHealth() {
        return this.health;
    }

    public Shots shoot(String shotType) {
        return new Shots(getPosition().getX() + 1, getPosition().getY(), shotType); // Shots fired to the right of the player
    }
}