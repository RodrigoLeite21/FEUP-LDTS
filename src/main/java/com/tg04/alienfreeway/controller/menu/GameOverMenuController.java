package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.model.menu.GameOverMenu;
import com.tg04.alienfreeway.states.MainMenuState;


public class GameOverMenuController extends MenuController {
    public GameOverMenuController(GameOverMenu model) {
        super(model);
    }

    @Override
    protected void executeSelectedOption(Game game) {
        GameOverMenu menu = (GameOverMenu) getModel();
        if (menu.isSelectedSpecific("play again")) {
            game.setState(new MainMenuState()); // Restart the game
        } else if (menu.isSelectedSpecific("use extra life")) {
            // Use extra life logic (if any)
            // Example: Check if the player has an extra life and revive them
        } else if (menu.isSelectedSpecific("quit")) {
            game.setState(null); // Quit the game
        }
    }
}
