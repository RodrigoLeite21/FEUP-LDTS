package com.tg04.alienfreeway.model.menu;

import java.util.Arrays;

public class ShopMenu extends MidGameMenu {
    public ShopMenu() {
        super();
        // Overriding entries for the shop menu
        super.entries = Arrays.asList("Buy", "Resume");
    }

    @Override
    public boolean isSelectedSpecific(String action) {
        return action.equalsIgnoreCase("buy") ? isSelected(0) : isSelected(1);
    }
}
