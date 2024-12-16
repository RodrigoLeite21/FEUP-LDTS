package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.PowerUpType;
import com.tg04.alienfreeway.model.game.elements.PowerUps;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.viewer.game.PowerUpsViewer;

import java.io.IOException;
import java.util.Iterator;
import java.util.Random;

public class PowerUpsController extends GameController {
    private long lastMovement;
    private long lastPowerUpSpawnTime = 0; // Track the last spawn time
    private final Random random = new Random();
    private PowerUpsViewer powerUpsViewer;

    public PowerUpsController(Road road) {
        super(road);
        this.lastMovement = 0;
        this.powerUpsViewer = new PowerUpsViewer(road.getPowerUps());
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 500) { // Move PowerUps every 500ms
            spawnPowerUps(time);
            movePowerUps();
            updatePowerUps();
            this.lastMovement = time;
        }
    }

    @Override
    public void render(GUI gui) throws IOException {
        powerUpsViewer.draw(gui);
    }

    private void movePowerUps() {
        Iterator<PowerUps> iterator = getModel().getPowerUps().iterator();

        while (iterator.hasNext()) {
            PowerUps pups = iterator.next();
            Position newPosition = new Position(pups.getPosition().getX() - 1, pups.getPosition().getY()); // Move left

            if (newPosition.getX() < 0) {
                iterator.remove(); // Remove PowerUps that move off the screen
            } else {
                pups.setPosition(newPosition);
            }
        }
    }

    private void updatePowerUps() {
        Iterator<PowerUps> iterator = getModel().getPowerUps().iterator();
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
        if (time - lastPowerUpSpawnTime >= 10000) { // Spawn every 10 seconds
            int spawnX = getModel().getWidth() - 1; // Rightmost X position
            int spawnY = random.nextInt(getModel().getHeight() - 2) + 1; // Random Y position (avoiding walls)
            PowerUpType type = PowerUpType.values()[random.nextInt(PowerUpType.values().length)];
            PowerUps newPowerUp = new PowerUps(new Position(spawnX, spawnY), type, 10);
            getModel().getPowerUps().add(newPowerUp);
            lastPowerUpSpawnTime = time;
        }
    }


}
