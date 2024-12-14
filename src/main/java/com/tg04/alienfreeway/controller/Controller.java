package com.tg04.alienfreeway.controller;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.viewer.Viewer;

import java.io.IOException;

public abstract class Controller<T> {
    private final T model;
    private Viewer<T> viewer;

    public Controller(T model) {
        this.model = model;
    }

    public T getModel() {
        return model;
    }

    public void render(GUI gui) throws IOException {
        if (viewer != null) {
            viewer.draw(gui);
        }
    }

    public abstract void step(Game game, GUI.ACTION action, long time) throws IOException;
}
