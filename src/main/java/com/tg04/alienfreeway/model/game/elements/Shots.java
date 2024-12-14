package com.tg04.alienfreeway.model.game.elements;

public class Shots extends Element {
    private final int damage;
    private final int speed;
    private final String type;

    public Shots(int x, int y, String type) {
        super(x, y);
        this.type = type;

        switch (type) {
            case "Bullet":
                this.damage = 1;
                this.speed = 2;
                break;
            case "Missile":
                this.damage = 3;
                this.speed = 1;
                break;
            case "Laser":
                this.damage = 2;
                this.speed = 3;
                break;
            case "Power Shot":
                this.damage = 5;
                this.speed = 1;
                break;
            default:
                throw new IllegalArgumentException("Unknown shot type: " + type);
        }
    }

    public int getDamage() {
        return damage;
    }

    public int getSpeed() {
        return speed;
    }

    public String getType() {
        return type;
    }
}