package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.menu.ShopMenu;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.states.GameState;
import com.tg04.alienfreeway.viewer.menu.MenuViewer;
import com.tg04.alienfreeway.viewer.menu.ShopMenuViewer;

import java.io.IOException;

public class ShopMenuController extends MenuController {
    private final Player player;
    MenuViewer menuViewer;

    public ShopMenuController(ShopMenu model, Player player) {
        super(model);
        this.player = player;
        menuViewer = new ShopMenuViewer(model);
    }

    @Override
    protected void executeSelectedOption(Game game) throws IOException {
        ShopMenu menu = (ShopMenu) getModel();
        int selectedIndex = menu.getSelectedIndex();

        switch (selectedIndex) {
            case 0: // Extra Life
                if (player.getWallet() >= 150) {
                    player.buyExtraLife();
                    player.deductWallet(150);
                    System.out.println("Extra Life purchased!");
                } else {
                    System.out.println("Not enough points for Extra Life.");
                }
                break;

            case 2: // Exit Shop
                game.setState(game.getPrevious_previous_State()); // Return to the game
                break;

            default:
                System.out.println("Invalid option.");
        }
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        switch (action) {
            case UP: getModel().previousEntry(); break;
            case DOWN: getModel().nextEntry(); break;
            case SELECT: executeSelectedOption(game); break;
        }
    }

    @Override
    public void render(GUI gui) throws IOException {
        if (menuViewer != null) {
            menuViewer.draw(gui);
        }
    }


}
