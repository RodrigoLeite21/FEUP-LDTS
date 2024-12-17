package com.tg04.alienfreeway.viewer.menu;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.menu.Menu;
import com.tg04.alienfreeway.viewer.Viewer;

public class MenuViewer extends Viewer<Menu> {
    private final String title;

    public MenuViewer(Menu menu, String title) {
        super(menu);
        this.title = title;
    }

    @Override

    protected void drawElements(GUI gui) {
        Menu menu = getModel();

        // Centered positions
        int centerX = 30; // Adjust based on screen width
        int centerY = 5;

        // Draw the title with two colors
        gui.drawTitle(new Position(centerX, centerY), "[ ALIEN FREE WAY ]", "#FFFFFF", "#FF0000");

        // Draw menu options below
        int y = centerY + 4; // Spacing after title
        for (int i = 0; i < menu.getNumberEntries(); i++) {
            String option = menu.getEntry(i);
            String color = menu.isSelected(i) ? "#FF0000" : "#AAAAAA";
            gui.drawText(new Position(centerX + 5, y), (menu.isSelected(i) ? "-> " : "   ") + option, color);
            y += 2;
        }
    }

}

