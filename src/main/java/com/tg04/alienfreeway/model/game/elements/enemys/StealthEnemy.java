package com.tg04.alienfreeway.model.game.elements.enemys;

import com.tg04.alienfreeway.model.game.elements.Element;
import com.tg04.alienfreeway.model.game.elements.Enemy;

public class StealthEnemy extends Enemy {
    private boolean visible;

    public StealthEnemy(int x, int y) {
        super(x, y, 3, 2); // 3 health, speed 2
        this.visible = false;
    }


    public void checkVisibility(Element player) {
        int dx = Math.abs(getPosition().getX() - player.getPosition().getX());
        this.visible = dx<= 3; // Becomes visible within 3 units of the player
    }

    public boolean isVisible() {
        return visible;
    }
}
