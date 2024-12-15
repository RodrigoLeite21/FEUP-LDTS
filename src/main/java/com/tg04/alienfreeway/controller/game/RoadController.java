// Updated RoadController with PowerUp Integration and Movement
package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.elements.Shots;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.states.GameOverState;
import com.tg04.alienfreeway.states.MidGameMenuState;


import java.io.IOException;
import java.util.Iterator;


public class RoadController extends GameController {
    private final PlayerController playerController;
    private final EnemyController enemyController;
    private final PowerUpsController powerUpsController;
    private final ShotsController shotsController;

    public RoadController(Road road) {
        super(road);
        System.out.println("RoadController initialized");
        this.powerUpsController = new PowerUpsController(road);
        this.playerController = new PlayerController(road);
        this.enemyController = new EnemyController(road);
        this.shotsController = new ShotsController(road);
    }



    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        Player player = getModel().getPlayer();
        if (action == GUI.ACTION.QUIT || player.getHealth() <= 0) {
            game.setState(new GameOverState(player));
        } else if (action == GUI.ACTION.PAUSE) {
            game.setState(new MidGameMenuState(player));
        } else {
            playerController.step(game, action, time);
            enemyController.step(game, action, time);
            powerUpsController.step(game, action, time);
            shotsController.step(game, action, time); // Move shots and check collisions

        }
    }


}
