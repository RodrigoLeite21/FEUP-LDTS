package com.aor.alienfreeway.controller.game;

import com.aor.alienfreeway.controller.Controller;

public abstract class GameController extends Controller<Road> {
    public GameController(Road road){
        super(road);
    }
}
