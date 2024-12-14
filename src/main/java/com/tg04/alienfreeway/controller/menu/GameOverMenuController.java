package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.model.menu.GameOverMenu;
import com.tg04.alienfreeway.states.MainMenuState;
import com.tg04.alienfreeway.viewer.menu.GameOverMenuViewer;
import com.tg04.alienfreeway.viewer.menu.MenuViewer;


public class GameOverMenuController extends MenuController {
    private final MenuViewer menuViewer;
    public GameOverMenuController(GameOverMenu model) {
        super(model);
        this.menuViewer = new GameOverMenuViewer(model);
    }

    @Override
    protected void executeSelectedOption(Game game) {
        GameOverMenu menu = (GameOverMenu) getModel();
        if (menu.isSelectedSpecific("play again")) {
            game.setState(new MainMenuState()); // Restart the game
        } else if (menu.isSelectedSpecific("use extra life")) {

        } else if (menu.isSelectedSpecific("quit")) {
            game.setState(null); // Quit the game
        }
    }
}
