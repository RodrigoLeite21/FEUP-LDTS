package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.controller.Controller;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.menu.Menu;
import com.tg04.alienfreeway.states.GameState;

import java.io.IOException;

public class MainMenuController extends Controller<Menu> {
    public MainMenuController(Menu menu) {
        super(menu);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        switch (action) {
            case UP:
                getModel().previousEntry();
                break;
            case DOWN:
                getModel().nextEntry();
                break;
            case SELECT:
                if (getModel().isSelectedSpecific("play")) {
                    game.setState(new GameState()); // Transition to the game
                } else if (getModel().isSelectedSpecific("quit")) {
                    game.setState(null); // Exit the game
                }
                break;
        }
    }
}
