package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.PowerUps;
import com.tg04.alienfreeway.model.game.road.Road;

import java.io.IOException;
import java.util.Iterator;

public class PowerUpsController extends GameController {
    private long lastMovement;

    public PowerUpsController(Road road) {
        super(road);
        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 500) { // Move PowerUps every 500ms
            movePowerUps();
            this.lastMovement = time;
        }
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
}
