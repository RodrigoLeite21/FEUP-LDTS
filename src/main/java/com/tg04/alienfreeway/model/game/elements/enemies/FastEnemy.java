package com.tg04.alienfreeway.model.game.elements.enemies;

import com.tg04.alienfreeway.model.game.elements.Enemy;

public class FastEnemy extends Enemy {
    public FastEnemy(int x, int y) {
        super(x, y, 2, 5, 50, 1); // Health: 2, Speed: 5, Value: 50
    }
}
