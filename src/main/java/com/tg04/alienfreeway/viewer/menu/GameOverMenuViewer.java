package com.tg04.alienfreeway.viewer.menu;

import com.tg04.alienfreeway.model.Position;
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
            Position position = new Position(10, 5 + i);
            if (model.isSelected(i)) {
                gui.drawText(position, "> " + model.getEntry(i), "#FFFFFF");
            } else {
                gui.drawText(position, "  " + model.getEntry(i), "#808080");
            }
        }
    }
}
