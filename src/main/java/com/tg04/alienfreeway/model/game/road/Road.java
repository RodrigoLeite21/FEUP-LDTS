package com.tg04.alienfreeway.model.game.road;

import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.elements.PowerUps;
import com.tg04.alienfreeway.model.game.elements.Wall;


import java.util.List;

public class Road {
    private final int width;
    private final int height;

    private Player player;

    private List<Enemy> enemys;
    private List<Wall> walls;
    private List<PowerUps> powerUps;

    public Road(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public List<Enemy> getEnemys() {
        return enemys;
    }

    public void setEnemys(List<Enemy> monsters) {
        this.enemys = monsters;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public void setWalls(List<Wall> walls) {
        this.walls = walls;
    }

    public void setPowerUps(List<PowerUps> powerUps) {
        this.powerUps = powerUps;
    }

    public boolean isEmpty(Position position) {
        for (Wall wall : walls)
            if (wall.getPosition().equals(position))
                return false;
        return true;
    }

    public boolean isEnemy(Position position) {
        for (Enemy enemy : enemys)
            if (enemy.getPosition().equals(position))
                return true;
        return false;
    }
}