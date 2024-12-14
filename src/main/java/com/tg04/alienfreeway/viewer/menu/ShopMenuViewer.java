package com.tg04.alienfreeway.viewer.menu;


import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.menu.Menu;


public class ShopMenuViewer extends MenuViewer {
    public ShopMenuViewer(Menu menu) {
        super(menu, "SHOP");
    }
    @Override
    protected void drawElements(GUI gui) {
        Menu menu = getModel();
        int y = 3; // Start drawing menu below the title

        // Draw the title
        gui.drawText(new Position(10, y), "SHOP", "#FFD700"); // Title in gold
        y += 3;

        // Display items and their prices
        String[] items = {"Speed Boost - 50 points", "Health Pack - 100 points", "Extra Life - 150 points"};
        for (int i = 0; i < items.length; i++) {
            String color = menu.isSelected(i) ? "#FFFF00" : "#FFFFFF"; // Highlight selected option
            gui.drawText(new Position(12, y), (menu.isSelected(i) ? "-> " : "   ") + items[i], color);
            y += 2; // Space out items vertically
        }

        // Add an exit option
        String exitOption = "Exit Shop";
        String exitColor = menu.isSelected(items.length) ? "#FFFF00" : "#FFFFFF";
        gui.drawText(new Position(12, y), (menu.isSelected(items.length) ? "-> " : "   ") + exitOption, exitColor);
    }
}
