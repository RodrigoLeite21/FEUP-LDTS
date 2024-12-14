package com.tg04.alienfreeway.viewer.game;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.elements.PowerUps;

public class PowerUpsViewer implements ElementViewer<PowerUps> {
    @Override
    public void draw(PowerUps powerUps, GUI gui) {
        gui.drawPowerUp(powerUps.getPosition());
    }
}

