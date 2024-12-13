package com.tg04.alienfreeway.controller.game;

import java.io.IOException;

public class RoadController extends GameController {
    private final PlayerController playerController;
    private final EnemyController enemyController;

    public RoadController(Road road) {
        super(road);

        this.playerController = new PlayerController(road);
        this.enemyController = new EnemyController(road);
    }

    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (action == GUI.ACTION.QUIT || getModel().getPlayer().getHealth() == 0)
            game.setState(new MenuState(new Menu()));
        else {
            playerController.step(game, action, time);
            enemyController.step(game, action, time);
        }
    }
}
