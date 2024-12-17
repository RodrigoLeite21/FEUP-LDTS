package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.elements.ShotType;
import com.tg04.alienfreeway.model.menu.ShopMenu;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.sound.SoundPlayer;
import com.tg04.alienfreeway.states.MidGameMenuState;
import com.tg04.alienfreeway.viewer.menu.MenuViewer;
import com.tg04.alienfreeway.viewer.menu.ShopMenuViewer;

import java.io.IOException;

public class ShopMenuController extends MenuController {
    private final Player player;
    final MenuViewer menuViewer;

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
            case 0: // Buy Weapon Laser
                if (buyItem(game, 700, "Weapon Laser purchased!")) {
                    player.setTemporaryWeapon(ShotType.LASER);
                }
                break;
            case 1: // Buy Weapon Missile
                if (buyItem(game, 1000, "Weapon Missile purchased!")) {
                    player.setTemporaryWeapon(ShotType.MISSILE);
                }
                break;
            case 2: // Buy Weapon Power Shot
                if (buyItem(game, 1500, "Weapon Power Shot purchased!")) {
                    player.setTemporaryWeapon(ShotType.POWER_SHOT);
                }
                break;
            case 3: // Buy Extra Life
                buyItem(game, 10000, "Extra Life purchased!");
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    private boolean buyItem(Game game, int cost, String successMessage) {
        if (player.getWallet() >= cost) {
            player.deductWallet(cost);
            if(successMessage.equals("Extra Life purchased!")){
                player.buyExtraLife();
            }
            System.out.println(successMessage);
            SoundPlayer.playSound("sounds/buy_item.wav"); // Play purchase sound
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
                SoundPlayer.playSound("sounds/menu_navigate.wav");
                getModel().previousEntry();
                break;
            case DOWN:
                SoundPlayer.playSound("sounds/menu_navigate.wav");
                getModel().nextEntry();
                break;
            case SELECT:
                SoundPlayer.playSound("sounds/menu_select.wav");
                executeSelectedOption(game);
                break;
            case PAUSE:
                SoundPlayer.playSound("sounds/menu_pause.wav");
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

