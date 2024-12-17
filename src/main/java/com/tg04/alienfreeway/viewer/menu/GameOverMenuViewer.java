package com.tg04.alienfreeway.viewer.menu;



import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Player;

import com.tg04.alienfreeway.model.menu.Menu;


public class GameOverMenuViewer extends MenuViewer {
    private final Player player;
    public GameOverMenuViewer(Menu menu, Player player) {
        super(menu, "GAME OVER");
        this.player = player;
    }

    @Override
    public void drawElements(GUI gui) {
        super.drawElements(gui);
        gui.drawText(new Position(2, 1), "High Score: " + player.getScore(), "#00FF00");
    }
}
