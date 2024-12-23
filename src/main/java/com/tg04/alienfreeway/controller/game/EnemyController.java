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


    private static final int WAVE_INTERVAL = 12000; // time in milliseconds for waves
    private static final int SPECIAL_ENEMY_SPAWN_INTERVAL = 120; // time in milliseconds for special enemy spawn

    public final EnemyViewer enemyViewer;
    private final Random random = new Random();



    public EnemyController(Road road) {
        super(road);
        this.enemyViewer = new EnemyViewer(road.getEnemies());
    }

    private void moveEnemies() {
        Iterator<Enemy> iterator = getModel().getEnemies().iterator();
        while (iterator.hasNext()) {
            Enemy enemy = iterator.next();
            Position currentPosition = enemy.getPosition();
            Position newPosition;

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

    public void checkCollisions() {
        Player player = getModel().getPlayer();
        List<Enemy> enemiesToRemove = new ArrayList<>();

        for (Enemy enemy : getModel().getEnemies()) {
            if (player.getPosition().equals(enemy.getPosition())) {
                System.out.println("Collision detected with: " + enemy.getClass().getSimpleName());

                // Apply damage only if player is not immune
                if (!player.hasTemporaryImmunity()) {
                    System.out.println("Dealing " + enemy.getDamage() + " damage to player.");
                    player.decreaseHealth(enemy.getDamage());
                }

                // Mark the enemy for removal
                enemiesToRemove.add(enemy);
            }
        }

        // Remove all colliding enemies
        getModel().getEnemies().removeAll(enemiesToRemove);
    }


    public boolean isCollidingWith(Player player, Enemy enemy) {
        List<Position> playerPositions = player.getOccupiedPositions(); // New method
        return playerPositions.contains(enemy.getPosition());
    }









    private void spawnEnemyWave(long time) {
        if (time - lastWaveTime > WAVE_INTERVAL) {
            List<Enemy> enemies = getModel().getEnemies();
            int spawnX = getModel().getWidth() - 1;

            System.out.println("Spawning wave...");
            System.out.println("Before spawning wave: " + enemies.size());
            int spawnCount = 0; // Track spawned enemies

            for (int y = 1; y < getModel().getHeight() - 1; y++) {
                BasicEnemy enemy = new BasicEnemy(spawnX, y);
                enemies.add(enemy);
                System.out.println("Spawning BasicEnemy at: (" + spawnX + ", " + y + ")");
            }
            System.out.println("Validating enemy wave...");
            boolean allBasicEnemies = enemies.stream().allMatch(e -> e instanceof BasicEnemy);
            System.out.println("All enemies are BasicEnemy: " + allBasicEnemies);

            System.out.println("Wave composition after spawning:");
            for (Enemy enemy : enemies) {
                System.out.println(" - " + enemy.getClass().getSimpleName() + " at " + enemy.getPosition());
            }

            System.out.println("Wave spawned: " + spawnCount + " enemies added.");
            System.out.println("After spawning wave: " + enemies.size());
            lastWaveTime = time;
        }


    }






    private void spawnSpecialEnemy(long time) {
        if (time - lastSpecialEnemySpawnTime > SPECIAL_ENEMY_SPAWN_INTERVAL) {
            List<Enemy> enemies = getModel().getEnemies();

            int spawnX = getModel().getWidth() - 1;
            int roadHeight = getModel().getHeight();

            if (roadHeight > 2) { // Ensure height is valid for spawning
                int spawnY = random.nextInt(roadHeight - 2) + 1;

                // Randomly generate any type of enemy, including BasicEnemy
                Enemy enemy = generateRandomEnemy(spawnX, spawnY);
                enemies.add(enemy);

                lastSpecialEnemySpawnTime = time;
            }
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

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        if (time - lastUpdateTime > 500) { // Update enemies every 500ms
            getModel().getPlayer().updatePowerUpTimers(); // Ensure power-ups are updated before collisions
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

}
