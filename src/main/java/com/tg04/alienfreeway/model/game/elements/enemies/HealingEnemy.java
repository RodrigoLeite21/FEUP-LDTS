package com.tg04.alienfreeway.model.game.elements.enemies;

import com.tg04.alienfreeway.model.game.elements.Enemy;

public class HealingEnemy extends Enemy {
    public HealingEnemy(int x, int y) {
        super(x, y, 5, 1, 25, 1); // Health: 5, Speed: 1, Value: 25
    }
}
