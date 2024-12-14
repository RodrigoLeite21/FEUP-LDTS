package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.states.GameState;
import com.tg04.alienfreeway.model.menu.MainMenu;

public class MainMenuController extends MenuController {
    public MainMenuController(MainMenu model) {
        super(model);
    }

    @Override
    protected void executeSelectedOption(Game game) {
        MainMenu menu = (MainMenu) getModel();
        if (menu.isSelectedSpecific("play")) {
            game.setState(new GameState());
        } else if (menu.isSelectedSpecific("quit")) {
            game.setState(null); // End the game
        }
    }
}

