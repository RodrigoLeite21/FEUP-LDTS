package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.controller.Controller;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.menu.Menu;
import com.tg04.alienfreeway.viewer.Viewer;

import java.io.IOException;

public abstract class MenuController extends Controller<Menu> {
    public MenuController(Menu model) {
        super(model);
    }
    protected abstract void executeSelectedOption(Game game) throws IOException;
}
