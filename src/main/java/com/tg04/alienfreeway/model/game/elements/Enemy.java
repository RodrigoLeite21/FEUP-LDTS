package com.tg04.alienfreeway.model.game.elements;

public class Enemy extends Element {
    private int health;
    private int speed;
    public Enemy(int x, int y, int health, int speed) {
        super(x, y);
        this.health = health;
        this.speed = speed;
    }
    public void decreaseEnemyHealth() {
        this.health--;
    }

    public void decreaseEnemyHealth(int x){
        this.health -= x;
    }

    public void increaseEnemyHealth(int health_rate){
        this.health += health_rate;
    }

    public int getEnemyHealth() {
        return this.health;
    }

    public int getSpeed() {
        return this.speed;
    }




}
