package com.tg04.alienfreeway.viewer.game;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.elements.PowerUps;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.viewer.Viewer;

import java.util.List;

public class PowerUpsViewer extends Viewer<List<PowerUps>> {
    public PowerUpsViewer(List<PowerUps> powerUps) {
        super(powerUps);
    }

    @Override
    protected void drawElements(GUI gui) {
        for (PowerUps powerUp : getModel()) {
            gui.drawPowerUp(powerUp.getPosition(), powerUp.getType());
        }
    }

}
