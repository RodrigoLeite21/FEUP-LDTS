package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.states.GameOverState;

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
        Player player = getModel().getPlayer();
        if (action == GUI.ACTION.QUIT || player.getHealth() == 0)
            game.setState(new GameOverState());
        else {
            playerController.step(game, action, time);
            enemyController.step(game, action, time);
        }
    }
}
