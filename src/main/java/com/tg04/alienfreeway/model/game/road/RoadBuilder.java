package com.tg04.alienfreeway.model.game.road;


import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.elements.Wall;
import com.tg04.alienfreeway.model.game.elements.Enemy;

import java.util.ArrayList;
import java.util.List;

public class RoadBuilder {
    public Road createRoad() {
        Road road = new Road(getWidth(), getHeight());

        road.setPlayer(createPlayer());
        road.setEnemys(createEnemys());
        road.setWalls(createWalls());

        return road;
    }

    protected int getWidth(){return 0;}

    protected  int getHeight(){return 0;}

    protected  List<Wall> createWalls(){return new ArrayList<>();}

    protected  List<Enemy> createEnemys(){return new ArrayList<>();}

    protected  Player createPlayer(){return new Player(1,2);}
}