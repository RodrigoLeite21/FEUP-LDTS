package com.tg04.alienfreeway.model.game.elements.enemies;

import com.tg04.alienfreeway.model.game.elements.Enemy;

public class FastEnemy extends Enemy {
    public FastEnemy(int x, int y) {
        super(x, y, 2, 2, 15, 2); // Health: 2, Speed: 2, Value: 15
    }
}
