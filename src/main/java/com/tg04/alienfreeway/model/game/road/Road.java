package com.tg04.alienfreeway.model.game.road;

import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.*;


import java.util.List;

public class Road {
    private final int width;
    private final int height;

    private Player player;

    private List<Element> enemies;
    private List<Wall> walls;
    private List<Element> powerUps;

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

    public Element getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public List<Element> getEnemies() {
        return enemies;
    }

    public void setEnemies(List<Element> monsters) {
        this.enemies = monsters;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public void setWalls(List<Wall> walls) {
        this.walls = walls;
    }

    public void setPowerUps(List<Element> powerUps) {
        this.powerUps = powerUps;
    }

    public boolean isEmpty(Position position) {
        for (Wall wall : walls)
            if (wall.getPosition().equals(position))
                return false;
        return true;
    }

    public boolean isEnemy(Position position) {
        for (Element enemy : enemies)
            if (enemy.getPosition().equals(position))
                return true;
        return false;
    }


}