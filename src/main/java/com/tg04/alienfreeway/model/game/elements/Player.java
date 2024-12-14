package com.tg04.alienfreeway.model.game.elements;

public class Player extends Element {

    private int health;
    private int wallet;
    private boolean extra_life = false;

    public Player(int x, int y) {
        super(x, y);
        this.health = 10;
        this.wallet = 0;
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

    public int getWallet() {
        return wallet;
    }

    public void addWallet(int x) {
        this.wallet += x;
    }

    public void deductWallet(int x) {
        this.wallet -= x;
    }

    public void buyExtraLife() {
        this.extra_life = true;
    }

    public void useExtraLife() {
        this.extra_life = false;
    }

    public void addExtraLife() {
        this.health += 100;
    }

    public boolean hasExtraLife() {
        return this.extra_life;
    }
}