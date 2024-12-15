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
        int y = 3; // Start drawing menu below the title

        // Draw the title
        gui.drawText(new Position(10, y), title, "#FF0000"); // Title in red
        y += 3;

        // Draw menu options
        for (int i = 0; i < menu.getNumberEntries(); i++) {
            String option = menu.getEntry(i);
            String color = menu.isSelected(i) ? "#FFFF00" : "#FFFFFF"; // Highlight selected option
            gui.drawText(new Position(12, y), (menu.isSelected(i) ? "-> " : "   ") + option, color);
            y += 2; // Space out options vertically
        }
    }
}
