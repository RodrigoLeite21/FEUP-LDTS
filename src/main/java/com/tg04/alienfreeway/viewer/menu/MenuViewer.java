package com.tg04.alienfreeway.viewer.menu;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.menu.Menu;
import com.tg04.alienfreeway.viewer.Viewer;

class MenuViewer extends Viewer<Menu> {
    private final String header;

    public MenuViewer(Menu menu, String header) {
        super(menu);
        this.header = header;
    }

    @Override
    protected void drawElements(GUI gui) {
        Menu menu = getModel();
        int y = 3; // Start drawing options below the header

        // Draw Header
        gui.drawText(new Position(10, y), header, "#FF4500"); // Orange header
        y += 2;

        // Draw Menu Options
        for (String option : menu.getOptions()) {
            String color = option.equals(menu.getSelectedOption()) ? "#FFFF00" : "#FFFFFF"; // Highlight selected option
            gui.drawText(new Position(10, y), option, color);
            y += 2; // Space out options vertically
        }

        gui.drawText(new Position(10, y + 2), "Press ENTER to select", "#00FF00");
    }
}