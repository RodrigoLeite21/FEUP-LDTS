// Updated RoadController with PowerUp Integration and Movement
package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.elements.PowerUps;
import com.tg04.alienfreeway.model.game.elements.PowerUpType;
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

    public RoadController(Road road) {
        super(road);
        this.powerUpsController = new PowerUpsController(road);
        this.playerController = new PlayerController(road);
        this.enemyController = new EnemyController(road);
    }

    private void moveShots() {
        Iterator<Shots> iterator = playerController.getActiveShots().iterator();
        while (iterator.hasNext()) {
            Shots shot = iterator.next();
            Position newPosition = new Position(shot.getPosition().getX() + 1, shot.getPosition().getY());

            boolean hit = false;
            for (Enemy enemy : getModel().getEnemies()) {
                if (enemy.getPosition().equals(newPosition)) {
                    enemy.decreaseEnemyHealth(shot.getDamage());
                    hit = true;
                    break; // Exit the loop once an enemy is hit
                }
            }

            if (hit) {
                iterator.remove(); // Remove the shot after hitting an enemy
            } else if (newPosition.getX() >= getModel().getWidth()) {
                iterator.remove(); // Remove the shot if it goes off the screen
            } else {
                shot.setPosition(newPosition); // Move the shot forward
            }
        }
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
            moveShots(); // Move shots and check collisions

        }
    }


}
