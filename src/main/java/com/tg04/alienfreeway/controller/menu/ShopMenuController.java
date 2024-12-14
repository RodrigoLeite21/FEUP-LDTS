package com.tg04.alienfreeway.controller.menu;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.states.GameState;
import com.tg04.alienfreeway.model.menu.ShopMenu;
import com.tg04.alienfreeway.states.ShopMenuState;

public class ShopMenuController extends MenuController {
    public ShopMenuController(ShopMenu model) {
        super(model);
    }

    @Override
    protected void executeSelectedOption(Game game) {
        ShopMenu menu = (ShopMenu) getModel();
        if (menu.isSelectedSpecific("buy")) {
            // Handle purchasing logic (this can be extended with more detailed logic)
            // Example: handle the purchasing logic, update player's inventory, etc.
        } else if (menu.isSelectedSpecific("resume")) {
            game.setState(new GameState()); // Resume the game
        }
    }
}
