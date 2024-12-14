package com.tg04.alienfreeway.viewer.menu;

import com.tg04.alienfreeway.model.menu.GameOverMenu;
import com.tg04.alienfreeway.gui.GUI;

import java.io.IOException;

public class GameOverMenuViewer implements MenuViewer {
    private final GameOverMenu model;

    public GameOverMenuViewer(GameOverMenu model) {
        this.model = model;
    }

    @Override
    public void drawElements(GUI gui) throws IOException {
        for (int i = 0; i < model.getNumberEntries(); i++) {
            if (model.isSelected(i)) {
                gui.drawText(10, 5 + i, "> " + model.getEntry(i), "#FFFFFF", "#000000");
            } else {
                gui.drawText(10, 5 + i, "  " + model.getEntry(i), "#808080", "#000000");
            }
        }
    }
}
