package com.tg04.alienfreeway.model.game.elements;

public class Enemy extends Element {
    private int health;
    public Enemy(int x, int y, int health) {
        super(x, y);
        this.health = health;
    }
    public void decreaseEnemyHealth() {
        this.health--;
    }

    public int getEnemyHealth() {
        return this.health;
    }
}
