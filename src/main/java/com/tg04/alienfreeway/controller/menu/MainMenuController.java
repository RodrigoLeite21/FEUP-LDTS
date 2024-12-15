package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.model.menu.MainMenu;
import com.tg04.alienfreeway.states.GameState;
import com.tg04.alienfreeway.viewer.menu.MainMenuViewer;
import com.tg04.alienfreeway.viewer.menu.MenuViewer;

import java.io.IOException;

public class MainMenuController extends MenuController {
    private final MenuViewer menuViewer;
    public MainMenuController(MainMenu model) {
        super(model);
        this.menuViewer = new MainMenuViewer(model);
    }

    @Override
    protected void executeSelectedOption(Game game) throws IOException {
        MainMenu menu = (MainMenu) getModel();
        if (menu.isSelectedSpecific("play")) {
            game.setState(new GameState());
        } else if (menu.isSelectedSpecific("quit")) {
            game.setState(null); // End the game
        }
    }
}

