package com.tg04.alienfreeway.model.game.elements.enemys;

import com.tg04.alienfreeway.model.game.elements.Enemy;

// A stronger ground-based enemy
public class ArmoredEnemy extends Enemy {
    private int armor;

    public ArmoredEnemy(int x, int y, int health, int speed, int armor) {
        super(x, y, health, speed);
        this.armor = armor;
    }

    public int getArmor() {
        return this.armor;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    @Override
    public void decreaseEnemyHealth() {
        if (armor > 0) {
            armor--; // Damage absorbed by armor
        } else {
            super.decreaseEnemyHealth(); // Damage health once armor is depleted
        }
    }
}
