package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.controller.Controller;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.menu.Menu;
import com.tg04.alienfreeway.viewer.Viewer;

import java.io.IOException;

public abstract class MenuController extends Controller<Menu> {
    private Viewer<Menu> viewer;
    public MenuController(Menu model) {
        super(model);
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
        if (viewer != null) {
            viewer.draw(gui);
        }
    }

    protected abstract void executeSelectedOption(Game game) throws IOException;
}
