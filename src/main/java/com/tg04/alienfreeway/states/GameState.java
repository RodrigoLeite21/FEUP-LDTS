package com.tg04.alienfreeway.states;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.controller.game.RoadController;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.road.LoaderRoadBuilder;
import com.tg04.alienfreeway.model.game.road.Road;


import java.io.IOException;

public class GameState implements State {
    private final RoadController roadController;

    public GameState() throws IOException {
        LoaderRoadBuilder roadBuilder = new LoaderRoadBuilder();
        Road road = roadBuilder.createRoad(); // Initialize the game road model with the builder
        this.roadController = new RoadController(road);
    }


    @Override
    public void step(Game game, GUI gui, long time) throws IOException {
        GUI.ACTION action = gui.getNextAction();
        roadController.step(game, action, time);
        roadController.render(gui);
    }
}