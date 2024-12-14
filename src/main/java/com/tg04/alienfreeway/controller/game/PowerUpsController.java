package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.controller.Controller;
import com.tg04.alienfreeway.gui.GUI;

import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.elements.PowerUps;
import com.tg04.alienfreeway.model.game.road.Road;

import java.io.IOException;
public class PowerUpsController extends GameController{
    private long lastMovement;
    public PowerUpsController(Road road) {
        super(road);
        this.lastMovement = 0;

    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 500) {
            for (PowerUps pups : getModel().getPowerUps())
                movePowerUps(pups, pups.getPosition().getRandomNeighbour());
            this.lastMovement = time;
        }
    }

    private void movePowerUps(PowerUps pups, Position position) {
        // Calculate the new position based on the enemy's speed
        Position newPosition = new Position(
                pups.getPosition().getX() - 1, // Move left by speed multiplier
                pups.getPosition().getY()                   // Y-coordinate remains constant
        );

        // Check if the new position is valid (e.g., not occupied)
        if (getModel().isEmpty(newPosition)) {
            pups.setPosition(newPosition);
        }


    }
}
