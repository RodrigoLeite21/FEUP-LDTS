package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.elements.ShotType;
import com.tg04.alienfreeway.model.menu.ShopMenu;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.states.GameState;
import com.tg04.alienfreeway.states.MidGameMenuState;
import com.tg04.alienfreeway.viewer.menu.MenuViewer;
import com.tg04.alienfreeway.viewer.menu.ShopMenuViewer;

import java.io.IOException;

public class ShopMenuController extends MenuController {
    private final Player player;
    MenuViewer menuViewer;

    public ShopMenuController(ShopMenu model, Player player) {
        super(model);
        this.player = player;
        this.menuViewer = new ShopMenuViewer(model, player);
    }

    @Override
    protected void executeSelectedOption(Game game) throws IOException {
        ShopMenu menu = (ShopMenu) getModel();
        int selectedIndex = menu.getSelectedIndex();

        // Weapons and Extra Life logic
        switch (selectedIndex) {
            case 0:
                if (buyItem(game, 0, "Weapon Bullet purchased!")) {
                    player.setShotType(ShotType.BULLET);
                }
                break;
            case 1: // Buy Weapon Laser
                if (buyItem(game, 1000, "Weapon Laser purchased!")) {
                    player.setShotType(ShotType.LASER);
                }
                break;
            case 2: // Buy Weapon Missile
                if (buyItem(game, 500, "Weapon Missile purchased!")) {
                    player.setShotType(ShotType.MISSILE);
                }
                break;
            case 3: // Buy Weapon Power Shot
                if (buyItem(game, 200, "Weapon Power Shot purchased!")) {
                    player.setShotType(ShotType.POWER_SHOT);
                }
                break;
            case 4: // Buy Extra Life
                buyItem(game, 0, "Extra Life purchased!");
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private boolean buyItem(Game game, int cost, String successMessage) throws IOException {
        if (player.getWallet() >= cost) {
            player.deductWallet(cost);
            if(successMessage == "Extra Life purchased!"){
                player.buyExtraLife();
            }
            System.out.println(successMessage);
            game.setState(game.getPreviousState()); // Return to the game
            return true; // Successful purchase
        } else {
            System.out.println("Not enough coins!");
            return false; // Failed purchase
        }
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        switch (action) {
            case UP:
                getModel().previousEntry();
                break;
            case DOWN:
                getModel().nextEntry();
                break;
            case SELECT:
                executeSelectedOption(game);
                break;
            case PAUSE:
                game.setState(new MidGameMenuState(player), false); // Do not overwrite previous state
                break;

        }
    }

    @Override
    public void render(GUI gui) throws IOException {
        if (menuViewer != null) {
            menuViewer.draw(gui);
        }
    }
}

