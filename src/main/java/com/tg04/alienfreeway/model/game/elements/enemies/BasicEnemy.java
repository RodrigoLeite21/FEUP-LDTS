package com.tg04.alienfreeway.model.game.elements.enemies;

import com.tg04.alienfreeway.model.game.elements.Enemy;

public class BasicEnemy extends Enemy {
    public BasicEnemy(int x, int y) {
        super(x, y, 3, 1, 1, 1); // Health: 3, Speed: 1, Value: 10
    }

    @Override
    public String toString() {
        return "BasicEnemy at " + getPosition() + " [Speed=" + getSpeed() + ", Health=" + getEnemyHealth() + "]";
    }
}
