package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.model.menu.MidGameMenu;
import com.tg04.alienfreeway.states.GameState;
import com.tg04.alienfreeway.states.ShopMenuState;
import com.tg04.alienfreeway.viewer.menu.MenuViewer;
import com.tg04.alienfreeway.viewer.menu.MidGameMenuViewer;

import java.io.IOException;

public class MidGameMenuController extends MenuController {
    MenuViewer menuViewer;
    public MidGameMenuController(MidGameMenu model) {
        super(model);
        this.menuViewer = new MidGameMenuViewer(model);
    }

    @Override
    protected void executeSelectedOption(Game game) throws IOException {
        MidGameMenu menu = (MidGameMenu) getModel();
        if (menu.isSelectedSpecific("resume")) {
            game.setState(new GameState()); // Resume the game
        } else if (menu.isSelectedSpecific("shop")) {
            game.setState(new ShopMenuState()); // Transition to Shop menu
        } else if (menu.isSelectedSpecific("quit")) {
            game.setState(null); // Quit the game
        }
    }
}
