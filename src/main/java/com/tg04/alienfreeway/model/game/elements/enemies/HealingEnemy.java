package com.tg04.alienfreeway.model.game.elements.enemies;

import com.tg04.alienfreeway.model.game.elements.Enemy;

public class HealingEnemy extends Enemy {
    private int heal_rate;
    public HealingEnemy(int x, int y) {
        super(x, y, 5, 2);
        this.heal_rate = 1;
    }

    public void heal(){
        if(super.getEnemyHealth() < 3){
            super.increaseEnemyHealth(heal_rate);
        }
    }
}
