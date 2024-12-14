package com.tg04.alienfreeway.viewer.game;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.elements.Shots;

public class ShotsViewer implements ElementViewer<Shots> {
    @Override
    public void draw(Shots shot, GUI gui) {
        gui.drawShot(shot.getPosition());
    }
}


