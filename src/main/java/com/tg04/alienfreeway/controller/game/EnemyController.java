
package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.viewer.game.EnemyViewer;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class EnemyController extends GameController {
    private long lastUpdateTime = 0;
    private final EnemyViewer enemyViewer;
    private final Random random = new Random();
    private static final int ENEMY_RESPAWN_INTERVAL = 3000; // 3 seconds for enemy respawn

    public EnemyController(Road road) {
        super(road);
        this.enemyViewer = new EnemyViewer(road.getEnemies());
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        if (time - lastUpdateTime > 500) { // Update every 500ms
            moveEnemies();
            checkAndRespawnEnemies(time);
            lastUpdateTime = time;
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

    private void checkAndRespawnEnemies(long time) {
        if (getModel().getEnemies().size() < 3) { // Keep enemies always at least 3
            respawnEnemies();
        }
    }

    private void respawnEnemies() {
        List<Enemy> enemies = getModel().getEnemies();
        int spawnX = getModel().getWidth() - 1;
        int spawnY = random.nextInt(getModel().getHeight() - 2) + 1; // Avoid walls

        // Add a new random enemy type
        int type = random.nextInt(3);
        Enemy enemy;
        switch (type) {
            case 0:
                enemy = new Enemy(spawnX, spawnY, 1, 10); // Basic Enemy
                break;
            case 1:
                enemy = new Enemy(spawnX, spawnY, 2, 15); // Faster Enemy
                break;
            default:
                enemy = new Enemy(spawnX, spawnY, 1, 20); // Tanky Enemy
                break;
        }
        enemies.add(enemy);
    }
}