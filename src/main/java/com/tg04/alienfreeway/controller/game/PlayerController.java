package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.elements.PowerUps;
import com.tg04.alienfreeway.model.game.elements.Shots;
import com.tg04.alienfreeway.model.game.road.Road;

import java.util.ArrayList;
import java.util.List;

public class PlayerController extends GameController {
    private long lastShotTime;
    private final List<Shots> activeShots;
    private final List<PowerUps> powerUpsList;

    public PlayerController(Road road) {
        super(road);
        this.lastShotTime = 0;
        this.activeShots = new ArrayList<>();
        this.powerUpsList = road.getPowerUps();
    }

    public void movePlayerLeft() {
        Player player = getModel().getPlayer();
        movePlayer(player.getPosition().getLeft());
    }

    public void movePlayerRight() {
        Player player = getModel().getPlayer();
        movePlayer(player.getPosition().getRight());
    }

    public void movePlayerUp() {
        Player player = getModel().getPlayer();
        movePlayer(player.getPosition().getUp());
    }

    public void movePlayerDown() {
        Player player = getModel().getPlayer();
        movePlayer(player.getPosition().getDown());
    }

    private void movePlayer(Position position) {
        if (getModel().isEmpty(position)) {
            getModel().getPlayer().setPosition(position);
            if (getModel().isEnemy(position)) {
                Player player = getModel().getPlayer();
                player.decreaseHealth(10); // Example: Player takes damage
            }
        }
    }

    private void fireShots(long time) {
        if (time - lastShotTime > 500) { // Fire every 500ms
            Player player = getModel().getPlayer();
            activeShots.add(player.shoot("Bullet")); // Example shot type
            lastShotTime = time;
        }
    }

    private void checkPowerUpCollision() {
        Player player = getModel().getPlayer();
        for (int i = 0; i < powerUpsList.size(); i++) {
            PowerUps powerUp = powerUpsList.get(i);
            if (player.getPosition().equals(powerUp.getPosition())) {
                player.activatePowerUp(powerUp.getType(), powerUp.getDuration());
                powerUpsList.remove(i);
                i--;
            }
        }
    }

    public List<Shots> getActiveShots() {
        return activeShots;
    }

    public void step(Game game, GUI.ACTION action, long time) {
        switch (action) {
            case LEFT:
                movePlayerLeft();
                break;
            case RIGHT:
                movePlayerRight();
                break;
            case UP:
                movePlayerUp();
                break;
            case DOWN:
                movePlayerDown();
                break;
        }
        fireShots(time); // Continuously fire shots
        checkPowerUpCollision(); // Check for PowerUps collected
        getModel().getPlayer().updatePowerUpTimers(); // Update active PowerUps
    }
}
