package com.tg04.alienfreeway.model.game.road;

import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.*;
import com.tg04.alienfreeway.model.game.elements.enemies.ArmoredEnemy;
import com.tg04.alienfreeway.model.game.elements.enemies.HealingEnemy;
import com.tg04.alienfreeway.model.game.elements.enemies.StealthEnemy;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RoadBuilder {
    private final int width = 80; // Road width
    private final int height = 24; // Road height
    private final Random random = new Random();

    public Road createRoad() {
        System.out.println("Starting road creation...");
        Road road = new Road(width, height);

        road.setPlayer(createPlayer());
        System.out.println("Player created at: " + road.getPlayer().getPosition());

        road.setEnemies(createEnemies());
        System.out.println("Enemies created: " + road.getEnemies().size());

        road.setWalls(createWalls());
        System.out.println("Walls created: " + road.getWalls().size());

        road.setPowerUps(createPowerUps());
        System.out.println("Power-ups created: " + road.getPowerUps().size());

        road.setShots(new ArrayList<>());
        System.out.println("Shots list initialized");

        System.out.println("Road creation complete.");
        return road;
    }

    private List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();

        // Add top and bottom boundary walls
        for (int x = 0; x < width; x++) {
            walls.add(new Wall(x, 0)); // Top wall
            walls.add(new Wall(x, height - 1)); // Bottom wall
        }

        // Add diagonal slashes as depicted in the image
        for (int y = 1; y < height - 1; y++) {
            if (y == 1 || y == height - 2) { // Top and bottom slashes
                for (int x = 0; x < width; x += 2) {
                    walls.add(new Wall(x, y));
                }
            }
        }

        return walls;
    }

    private Player createPlayer() {
        // Create player at the leftmost position inside the road
        return new Player(0, height / 2); // Center vertically
    }

    private List<Enemy> createEnemies() {
        List<Enemy> enemies = new ArrayList<>();
        int spawnX = width - 1; // Spawn enemies at the right edge

        // Generate enemies in different Y-axis positions
        for (int i = 0; i < 3; i++) { // Spawn 3 enemies
            int spawnY = getRandomYPosition();
            Enemy enemy;

            // Assign enemy type based on index
            if (i == 0) {
                enemy = new ArmoredEnemy(spawnX, spawnY);
            } else if (i == 1) {
                enemy = new HealingEnemy(spawnX, spawnY);
            } else {
                enemy = new StealthEnemy(spawnX, spawnY);
            }

            enemies.add(enemy);
        }

        return enemies;
    }

    private List<PowerUps> createPowerUps() {
        List<PowerUps> powerUps = new ArrayList<>();
        int spawnX = width - 10; // Spawn power-ups near the right edge

        // Generate 3 power-ups, one for each type
        for (PowerUpType type : PowerUpType.values()) {
            int spawnY = getRandomYPosition();
            powerUps.add(new PowerUps(new Position(spawnX, spawnY), type, 10)); // Duration set to 10 seconds
        }

        return powerUps;
    }

    private int getRandomYPosition() {
        // Generate a random Y-axis position that avoids the boundary walls
        return random.nextInt(height - 2) + 1; // Avoid y = 0 and y = height - 1
    }
}
