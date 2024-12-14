package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.controller.Controller;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.menu.Menu;

import java.io.IOException;

public abstract class MenuController extends Controller<Menu> {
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

    protected abstract void executeSelectedOption(Game game) throws IOException;
}
