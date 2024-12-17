package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.menu.GameOverMenu;
import com.tg04.alienfreeway.states.GameState;
import com.tg04.alienfreeway.states.MainMenuState;
import com.tg04.alienfreeway.viewer.menu.GameOverMenuViewer;
import com.tg04.alienfreeway.viewer.menu.MenuViewer;

import java.io.IOException;


public class GameOverMenuController extends MenuController {
    private final MenuViewer menuViewer;
    private Player player;
    public GameOverMenuController(GameOverMenu model, Player player) {
        super(model);
        this.menuViewer = new GameOverMenuViewer(model, player);
        this.player = player;
    }

    @Override
    protected void executeSelectedOption(Game game) throws IOException {
        GameOverMenu menu = (GameOverMenu) getModel();
        if (menu.isSelectedSpecific("use extra life")) {
            if (player.hasExtraLife()) {
                System.out.println("Using Extra Life...");
                player.useExtraLife();  // Consume the extra life
                player.setHealth(10);    // Restore health to full

                // Return to the previous game state (resume the game)
                game.setState(game.getPreviousState());
            } else {
                System.out.println("No extra lives available!");
            }
        } else if (menu.isSelectedSpecific("restart")) {
            game.setState(new GameState()); // Restart the game
        } else if (menu.isSelectedSpecific("quit")) {
            game.setState(null); // Quit the game
        }
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        switch (action) {
            case UP: getModel().previousEntry(); break;
            case DOWN: getModel().nextEntry(); break;
            case SELECT: executeSelectedOption(game); break;
        }
    }

    @Override
    public void render(GUI gui) throws IOException {
        if (menuViewer != null) {
            menuViewer.draw(gui);

        }
    }

}
