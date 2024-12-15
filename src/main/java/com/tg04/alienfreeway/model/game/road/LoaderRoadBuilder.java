package com.tg04.alienfreeway.model.game.road;

import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.elements.PowerUps;
import com.tg04.alienfreeway.model.game.elements.Wall;
import com.tg04.alienfreeway.model.game.elements.enemies.ArmoredEnemy;
import com.tg04.alienfreeway.model.game.elements.enemies.HealingEnemy;
import com.tg04.alienfreeway.model.game.elements.enemies.StealthEnemy;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LoaderRoadBuilder extends RoadBuilder {

    private final List<String> lines;
    private final Random random = new Random();

    public LoaderRoadBuilder() throws IOException {
        URL resource = LoaderRoadBuilder.class.getResource("/background/road.txt");
        if (resource == null) throw new IOException("Background file not found");

        BufferedReader br = new BufferedReader(new FileReader(resource.getFile()));
        lines = readLines(br);
    }

    private List<String> readLines(BufferedReader br) throws IOException {
        List<String> lines = new ArrayList<>();
        for (String line; (line = br.readLine()) != null; ) {
            if (!line.trim().isEmpty()) { // Skip empty lines
                lines.add(line);
            }
        }
        return lines;
    }

    @Override
    protected int getWidth() {
        int width = 0;
        for (String line : lines) {
            width = Math.max(width, line.length());
        }
        return width;
    }

    @Override
    protected int getHeight() {
        return lines.size();
    }

    @Override
    protected List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();

        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x++) {
                char c = line.charAt(x);
                if (c == '#' || c == '/') {
                    walls.add(new Wall(x, y));
                }
            }
        }
        return walls;
    }

    @Override
    protected List<Enemy> createEnemies() {
        List<Enemy> enemies = new ArrayList<>();
        int enemyCount = 5;

        int roadWidth = getWidth();
        int spawnX = roadWidth - 2;

        int topWallY = findTopWall();
        int bottomWallY = findBottomWall();

        // Define the valid range between the walls
        int roadStartY = topWallY + 1; // First row inside the road
        int roadEndY = bottomWallY - 1; // Last row inside the road

        for (int i = 0; i < enemyCount; i++) {
            int randomY = random.nextInt(roadEndY - roadStartY + 1) + roadStartY;
            enemies.add(generateRandomEnemy(spawnX, randomY));
        }

        return enemies;
    }

    private int findTopWall() {
        for (int y = 0; y < lines.size(); y++) {
            if (lines.get(y).contains("/")) {
                return y;
            }
        }
        throw new IllegalStateException("Top wall not found.");
    }

    private int findBottomWall() {
        for (int y = lines.size() - 1; y >= 0; y--) {
            if (lines.get(y).contains("/")) {
                return y;
            }
        }
        throw new IllegalStateException("Bottom wall not found.");
    }

    private Enemy generateRandomEnemy(int x, int y) {
        int enemyType = random.nextInt(3);

        switch (enemyType) {
            case 0:
                return new ArmoredEnemy(x, y);
            case 1:
                return new HealingEnemy(x, y);
            case 2:
                return new StealthEnemy(x, y);
            default:
                throw new IllegalStateException("Unexpected enemy type");
        }
    }

    @Override
    protected Player createPlayer() {
        for (int y = 0; y < lines.size(); y++) {
            String line = lines.get(y);
            for (int x = 0; x < line.length(); x++) {
                if (line.charAt(x) == 'P') {
                    return new Player(x, y);
                }
            }
        }
        throw new IllegalStateException("Player position not found in road.txt");
    }

    @Override
    public List<PowerUps> createPowerUps() {
        // Optional: Implement logic to create PowerUps if needed
        return new ArrayList<>();
    }
}
