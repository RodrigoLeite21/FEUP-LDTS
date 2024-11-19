package com.map.alienfreeway;

import com.googlecode.lanterna.graphics.TextGraphics;

import java.io.IOException;

public abstract class Element {
    protected Position position;
    protected int health;
    protected Weapon weapon;

    public Element(Position position, int health,  Weapon weapon) {
        this.health = health;
        this.position = position;
        this.weapon = weapon;
    }

    // health
    public int getHealth() { return health; }

    public void setHealth(int health) { this.health = health; }

    public void takeDamage(int amount) {
        health -= amount;
        if (health < 0) {
            health = 0;
        }
    }

    // weapon
    Weapon getWeapon() { return weapon; }

    public void setWeapon(Weapon weapon) { this.weapon = weapon; }

    // position
    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }


    // terminal draw
    public abstract void draw(TextGraphics graphics) throws IOException;
}