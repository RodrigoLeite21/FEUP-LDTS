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
import com.tg04.alienfreeway.viewer.game.PowerUpsViewer;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class RoadController extends GameController {
    private final PlayerController playerController;
    private final EnemyController enemyController;
    private final List<PowerUps> powerUpsList;
    private long lastPowerUpSpawnTime = 0; // Track the last spawn time
    private final Random random = new Random();

    public RoadController(Road road) {
        super(road);
        this.powerUpsList = road.getPowerUps();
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

    private void updatePowerUps() {
        Iterator<PowerUps> iterator = powerUpsList.iterator();
        while (iterator.hasNext()) {
            PowerUps powerUp = iterator.next();
            Position newPosition = new Position(powerUp.getPosition().getX() - 1, powerUp.getPosition().getY()); // Move left

            if (newPosition.getX() < 0) {
                iterator.remove(); // Remove PowerUps that go off the screen
            } else {
                powerUp.setPosition(newPosition);
            }

            // Check for collision with the player
            if (getModel().getPlayer().getPosition().equals(powerUp.getPosition())) {
                getModel().getPlayer().activatePowerUp(powerUp.getType(), powerUp.getDuration());
                iterator.remove();
            }
        }
    }

    private void spawnPowerUps(long time) {
        if (time - lastPowerUpSpawnTime >= 5000) { // Spawn every 5 seconds
            int spawnX = getModel().getWidth() - 1; // Rightmost X position
            int spawnY = random.nextInt(getModel().getHeight() - 2) + 1; // Random Y position (avoiding walls)
            PowerUpType type = PowerUpType.values()[random.nextInt(PowerUpType.values().length)];
            PowerUps newPowerUp = new PowerUps(new Position(spawnX, spawnY), type, 10);
            powerUpsList.add(newPowerUp);
            lastPowerUpSpawnTime = time;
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
            moveShots(); // Move shots and check collisions
            updatePowerUps(); // Move PowerUps left and check collisions
            spawnPowerUps(time); // Spawn new PowerUps periodically
        }
    }

    public void renderPowerUps(GUI gui) throws IOException {
        new PowerUpsViewer(getModel().getPowerUps()).draw(gui);
    }
}
