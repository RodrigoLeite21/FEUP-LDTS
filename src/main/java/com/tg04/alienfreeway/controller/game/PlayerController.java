package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.elements.PowerUps;
import com.tg04.alienfreeway.model.game.elements.Shots;
import com.tg04.alienfreeway.model.game.elements.ShotType;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.viewer.game.PlayerViewer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PlayerController extends GameController {
    private long lastShotTime;
    private final List<Shots> activeShots;
    private final List<PowerUps> powerUpsList;
    private static final long DEFAULT_SHOT_COOLDOWN = 500; // Default cooldown for firing bullets
    private PlayerViewer playerViewer;

    public PlayerController(Road road) {
        super(road);
        this.lastShotTime = 0;
        this.activeShots = new ArrayList<>();
        this.powerUpsList = road.getPowerUps();
        this.playerViewer = new PlayerViewer(road.getPlayer());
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
        Player player = getModel().getPlayer();
        long cooldown = player.hasDoubleShotSpeed() ? DEFAULT_SHOT_COOLDOWN / 2 : DEFAULT_SHOT_COOLDOWN; // Adjust based on PowerUp

        if (time - lastShotTime >= cooldown) {
            int shotX = player.getPosition().getX() + 1;
            int shotY = player.getPosition().getY();
            activeShots.add(new Shots(shotX, shotY, ShotType.BULLET)); // Fire a default BULLET shot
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

    @Override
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
        fireShots(time); // Continuously fire BULLET shots
        checkPowerUpCollision(); // Check for PowerUps collected
        getModel().getPlayer().updatePowerUpTimers(); // Update active PowerUps
    }

    @Override
    public void render(GUI gui) throws IOException {
        playerViewer.draw(gui);
    }
}
