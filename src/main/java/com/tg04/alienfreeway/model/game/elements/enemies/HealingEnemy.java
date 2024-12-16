package com.tg04.alienfreeway.model.game.elements.enemies;

import com.tg04.alienfreeway.model.game.elements.Enemy;

public class HealingEnemy extends Enemy {
    private int heal_rate;
    public HealingEnemy(int x, int y) {
        super(x, y, 4, 1, 25, 1); // Health: 4, Speed: 1, Value: 25

        this.heal_rate = 1;
    }

    public void heal(){
        if(super.getEnemyHealth() < 3){
            super.increaseEnemyHealth(heal_rate);
        }
    }
}
