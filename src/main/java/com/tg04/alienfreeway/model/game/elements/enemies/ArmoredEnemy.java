package com.tg04.alienfreeway.model.game.elements.enemies;

import com.tg04.alienfreeway.model.game.elements.Enemy;

// A stronger ground-based enemy
public class ArmoredEnemy extends Enemy {
    private int armor;

    public ArmoredEnemy(int x, int y) {
        super(x, y, 5, 1, 20, 2); // Health: 5, Speed: 1, Value: 20

        this.armor = 10;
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
            armor--;
        } else {
            super.decreaseEnemyHealth();
        }
    }
}
