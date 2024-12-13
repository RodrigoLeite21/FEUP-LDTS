package com.map.alienfreeway.model.menu;

import java.util.Arrays;

class ShopMenu extends Menu {
    public ShopMenu() {
        super(Arrays.asList("Buy Weapons", "Buy Miscellaneous", "Back"));
    }

    @Override
    public boolean isSelectedSpecific(String action) {
        switch (action.toLowerCase()) {
            case "buy weapons":
                return isSelected(0);
            case "buy miscellaneous":
                return isSelected(1);
            case "back":
                return isSelected(2);
            default:
                return false;
        }
    }
}

