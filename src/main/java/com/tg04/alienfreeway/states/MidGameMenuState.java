package com.tg04.alienfreeway.states;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.controller.menu.MidGameMenuController;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.menu.MidGameMenu;

import java.io.IOException;


class MidGameMenuState implements State {
    private final MidGameMenuController midGameMenuController;

    public MidGameMenuState() {
        MidGameMenu midGameMenu = new MidGameMenu(); // Initialize the mid-game menu model
        this.midGameMenuController = new MidGameMenuController(midGameMenu);
    }

    @Override
    public void step(Game game, GUI gui, long time) throws IOException {
        GUI.ACTION action = gui.getNextAction();
        midGameMenuController.step(game, action, time);
    }

}