package com.tg04.alienfreeway.model.game.road;


import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.elements.PowerUps;
import com.tg04.alienfreeway.model.game.elements.Wall;
import com.tg04.alienfreeway.model.game.elements.Enemy;

import java.util.ArrayList;
import java.util.List;

public abstract class RoadBuilder {
    public Road createRoad() {
        Road road = new Road(getWidth(), getHeight());

        road.setPlayer(createPlayer());
        road.setEnemies(createEnemys());
        road.setWalls(createWalls());
        road.setPowerUps(createPowerUps());

        return road;
    }

    protected abstract int getWidth();

    protected abstract int getHeight();

    protected abstract List<Wall> createWalls();

    protected abstract List<Enemy> createEnemys();

    protected abstract List<PowerUps> createPowerUps();

    protected abstract Player createPlayer();

}