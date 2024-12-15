package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.road.Road;

import java.util.Iterator;

public class EnemyController extends GameController {
    private long lastUpdateTime = 0;

    public EnemyController(Road road) {
        super(road);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        if (time - lastUpdateTime > 500) { // Update every 500ms
            moveEnemies();
            lastUpdateTime = time;
        }
    }

    private void moveEnemies() {
        Iterator<Enemy> iterator = getModel().getEnemies().iterator();

        while (iterator.hasNext()) {
            Enemy enemy = iterator.next();
            Position newPosition = new Position(
                    enemy.getPosition().getX() - enemy.getSpeed(), // Move left by speed
                    enemy.getPosition().getY()
            );

            if (newPosition.getX() < 0) {
                iterator.remove(); // Remove enemy if it goes off-screen
            } else {
                enemy.setPosition(newPosition); // Update position
            }
        }
    }
}
