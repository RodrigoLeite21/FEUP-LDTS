package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.road.Road;

import java.io.IOException;

public class EnemyController extends GameController {
    private long lastMovement;

    public EnemyController(Road road) {
        super(road);
        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 500) {
            for (Enemy enemy : getModel().getEnemies())
                moveEnemy(enemy, enemy.getPosition().getRandomNeighbour());
            this.lastMovement = time;
        }
    }

    private void moveEnemy(Enemy enemy, Position position) {
        // Calculate the new position based on the enemy's speed
        Position newPosition = new Position(
                enemy.getPosition().getX() - enemy.getSpeed(), // Move left by speed multiplier
                enemy.getPosition().getY()                   // Y-coordinate remains constant
        );

        // Check if the new position is valid (e.g., not occupied)
        if (getModel().isEmpty(newPosition)) {
            enemy.setPosition(newPosition);

            // Check if the enemy collides with the player
            if (getModel().getPlayer().getPosition().equals(newPosition)) {
                Player player = getModel().getPlayer();
                player.decreaseHealth(); // Decrease player's health upon collision

            }
        }
    }

}