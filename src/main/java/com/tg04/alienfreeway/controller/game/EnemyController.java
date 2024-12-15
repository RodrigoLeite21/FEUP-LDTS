package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.viewer.game.EnemyViewer;

import java.io.IOException;
import java.util.Iterator;

public class EnemyController extends GameController {
    private long lastMovement;
    private EnemyViewer enemyViewer;

    public EnemyController(Road road) {
        super(road);
        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 500) { // Move enemies every 500ms
            moveEnemies();
            this.lastMovement = time;
            this.enemyViewer = new EnemyViewer(getModel().getEnemies());
        }
    }

    @Override
    public void render(GUI gui) throws IOException {
        enemyViewer.draw(gui);
    }

    private void moveEnemies() {
        Iterator<Enemy> iterator = getModel().getEnemies().iterator();
        while (iterator.hasNext()) {
            Enemy enemy = iterator.next();
            Position newPosition = new Position(
                    enemy.getPosition().getX() - enemy.getSpeed(), // Move left
                    enemy.getPosition().getY()
            );

            // Check for collision with the player
            if (getModel().getPlayer().getPosition().equals(newPosition)) {
                getModel().getPlayer().decreaseHealth(); // Decrease player's health
                iterator.remove(); // Remove enemy after collision
                continue;
            }

            // Remove enemy if it moves off the screen
            if (newPosition.getX() < 0) {
                iterator.remove();
            } else {
                enemy.setPosition(newPosition); // Update position
            }
        }
    }
}
