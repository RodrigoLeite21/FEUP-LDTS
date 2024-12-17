package com.tg04.alienfreeway.viewer.menu;


import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.menu.Menu;


public class ShopMenuViewer extends MenuViewer {
    private final Player player;
    public ShopMenuViewer(Menu menu, Player player) {
        super(menu, "Shop Menu");
        this.player = player;
    }

    @Override
    protected void drawElements(GUI gui) {
        super.drawElements(gui); // Draw the default menu options

        // Display the player's wallet at the top-right corner
        gui.drawText(new Position(2, 1), "Wallet: " + player.getWallet(), "#00FF00"); // Green color
    }
}
