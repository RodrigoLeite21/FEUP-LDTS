package com.tg04.alienfreeway.model.game.elements.enemies;

import com.tg04.alienfreeway.model.game.elements.Element;
import com.tg04.alienfreeway.model.game.elements.Enemy;

public class StealthEnemy extends Enemy {
    private boolean visible;

    public StealthEnemy(int x, int y) {
        super(x, y, 3, 2);
        this.visible = false;
    }


    public void checkVisibility(Element player) {
        int dx = Math.abs(getPosition().getX() - player.getPosition().getX());
        this.visible = dx<= 3;
    }

    public boolean isVisible() {
        return visible;
    }

    @Override
    public void decreaseEnemyHealth() {
        if (visible)
            super.decreaseEnemyHealth();
    }
}
