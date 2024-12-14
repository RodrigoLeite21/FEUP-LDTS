package com.tg04.alienfreeway.states;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.controller.menu.GameOverMenuController;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.menu.GameOverMenu;

import java.io.IOException;

public class GameOverState implements State {
    private final GameOverMenuController gameOverMenuController;

    public GameOverState() {
        GameOverMenu gameOverMenu = new GameOverMenu(); // Initialize the game-over menu model
        this.gameOverMenuController = new GameOverMenuController(gameOverMenu);
    }

    @Override
    public void step(Game game, GUI gui, long time) throws IOException {
        GUI.ACTION action = gui.getNextAction();
        gameOverMenuController.step(game, action, time);
    }

}