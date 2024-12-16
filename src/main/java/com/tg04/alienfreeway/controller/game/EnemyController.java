// Refactored EnemyController: Supports continuous special enemy spawning and waves of basic enemies
package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.elements.enemies.*;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.viewer.game.EnemyViewer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class EnemyController extends GameController {
    private long lastUpdateTime = 0;
    private long lastWaveTime = 0;
    private long lastSpecialEnemySpawnTime = 0;

    private static final int ENEMY_RESPAWN_INTERVAL = 3000; // 3 seconds for respawn logic
    private static final int WAVE_INTERVAL = 20000; // 20 seconds for waves
    private static final int SPECIAL_ENEMY_SPAWN_INTERVAL = 100; // 7 seconds for special enemy spawn

    private final EnemyViewer enemyViewer;
    private final Random random = new Random();

    public EnemyController(Road road) {
        super(road);
        this.enemyViewer = new EnemyViewer(road.getEnemies());
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        if (time - lastUpdateTime > 500) { // Update enemies every 500ms
            moveEnemies();
            checkCollisions();
            spawnEnemyWave(time);
            spawnSpecialEnemy(time);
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
            Position currentPosition = enemy.getPosition();
            Position newPosition;

            // Specialized movement for ZigZagEnemy
            if (enemy instanceof ZigZagEnemy) {
                ((ZigZagEnemy) enemy).moveZigZag();
                newPosition = enemy.getPosition();
            } else {
                newPosition = new Position(currentPosition.getX() - enemy.getSpeed(), currentPosition.getY());
            }

            // Remove enemy if it moves off-screen
            if (newPosition.getX() < 0) {
                iterator.remove();
            } else {
                enemy.setPosition(newPosition);
            }

            // Update visibility for StealthEnemy
            if (enemy instanceof StealthEnemy) {
                ((StealthEnemy) enemy).updateVisibility(getModel().getPlayer());
            }
        }
    }

    private void checkCollisions() {
        Player player = getModel().getPlayer();
        List<Enemy> currentEnemies = new ArrayList<>(getModel().getEnemies());
        boolean collisionDetected = false; // Ensures damage is applied only once per step

        for (Enemy enemy : currentEnemies) {
            if (player.getPosition().equals(enemy.getPosition())) {
                if (!collisionDetected) {
                    // Apply damage only for the first detected collision
                    System.out.println("Collision detected with " + enemy.getClass().getSimpleName() +
                            ". Dealing " + enemy.getDamage() + " damage.");
                    player.decreaseHealth(enemy.getDamage());
                    collisionDetected = true;
                }
                System.out.println("Removing enemy: " + enemy.getClass().getSimpleName());
                getModel().getEnemies().remove(enemy); // Remove the enemy after collision
            }
        }

        // Log the player's health for debugging
        System.out.println("Player health after collision: " + player.getHealth());
    }





    private void spawnEnemyWave(long time) {
        if (time - lastWaveTime > WAVE_INTERVAL) {
            List<Enemy> enemies = getModel().getEnemies();
            int spawnX = getModel().getWidth() - 1;

            // Spawn a wave of BasicEnemies across the road
            for (int y = 1; y < getModel().getHeight() - 1; y++) {
                enemies.add(new BasicEnemy(spawnX, y));
            }

            lastWaveTime = time;
        }
    }

    private void spawnSpecialEnemy(long time) {
        if (time - lastSpecialEnemySpawnTime > SPECIAL_ENEMY_SPAWN_INTERVAL) {
            List<Enemy> enemies = getModel().getEnemies();

            int spawnX = getModel().getWidth() - 1;
            int spawnY = random.nextInt(getModel().getHeight() - 2) + 1;

            // Randomly generate any type of enemy, including BasicEnemy
            Enemy enemy = generateRandomEnemy(spawnX, spawnY);
            enemies.add(enemy);

            lastSpecialEnemySpawnTime = time;
        }
    }

    private Enemy generateRandomEnemy(int x, int y) {
        int type = random.nextInt(6); // Now includes 6 types, BasicEnemy + 5 special types
        Enemy enemy;
        switch (type) {
            case 0:
                enemy = new BasicEnemy(x, y);
                break;
            case 1:
                enemy = new ArmoredEnemy(x, y);
                break;
            case 2:
                enemy = new FastEnemy(x, y);
                break;
            case 3:
                enemy = new HealingEnemy(x, y);
                break;
            case 4:
                enemy = new StealthEnemy(x, y);
                break;
            case 5:
                enemy = new ZigZagEnemy(x, y);
                break;
            default:
                enemy = new BasicEnemy(x, y); // Fallback
                break;
        }
        return enemy;
    }
}
