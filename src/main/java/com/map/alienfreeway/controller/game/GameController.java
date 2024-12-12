package com.map.alienfreeway.controller.game;

import com.map.alienfreeway.controller.Controller;

public abstract class GameController extends Controller<Road> {
    public GameController(Road road){
        super(road);
    }
}
