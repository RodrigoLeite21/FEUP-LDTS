package com.tg04.alienfreeway.model.menu;

import java.util.Arrays;

public class ShopMenu extends MidGameMenu {
    public ShopMenu() {
        super();
        // Add weapons and extra life to the shop menu
        super.entries = Arrays.asList("Weapon 1 - 100 coins", "Weapon 2 - 200 coins", "Extra Life - 150 coins");
    }

    @Override
    public boolean isSelectedSpecific(String action) {
        // Allow checks for specific options if needed
        return action.equalsIgnoreCase("weapon1") ? isSelected(0) :
                action.equalsIgnoreCase("weapon2") ? isSelected(1) :
                        action.equalsIgnoreCase("extralife") && isSelected(2);
    }
}

