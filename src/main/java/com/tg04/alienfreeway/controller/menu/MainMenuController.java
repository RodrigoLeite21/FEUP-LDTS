package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.menu.MainMenu;
import com.tg04.alienfreeway.sound.SoundPlayer;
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

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        switch (action) {
            case UP: SoundPlayer.playSound("sounds/menu_navigate.wav"); getModel().previousEntry(); break;
            case DOWN: SoundPlayer.playSound("sounds/menu_navigate.wav"); getModel().nextEntry(); break;
            case SELECT: SoundPlayer.playSound("sounds/menu_select.wav"); executeSelectedOption(game); break;
        }
    }

    @Override
    public void render(GUI gui) throws IOException {
        if (menuViewer != null) {
            menuViewer.draw(gui);
        }
    }
}

