package com.tg04.alienfreeway.viewer.menu;

import com.tg04.alienfreeway.model.menu.ShopMenu;
import com.tg04.alienfreeway.gui.GUI;

import java.io.IOException;

public class ShopMenuViewer implements MenuViewer {
    private final ShopMenu model;

    public ShopMenuViewer(ShopMenu model) {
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
