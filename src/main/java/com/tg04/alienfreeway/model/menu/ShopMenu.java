package com.tg04.alienfreeway.model.menu;

import java.util.Arrays;

public class ShopMenu extends MidGameMenu {
    public ShopMenu() {
        super();
        super.entries = Arrays.asList("Default - Free", "Laser - 1000 coins", "Missile - 500 coins", "Power Shot - 200 coins", "Extra Life - 10 000 coins");
    }

    @Override
    public boolean isSelectedSpecific(String action) {
        // Allow checks for specific options if needed
        return action.equalsIgnoreCase("default") ? isSelected(0) :
                action.equalsIgnoreCase("weapon1") ? isSelected(1) :
                        action.equalsIgnoreCase("weapon2") ? isSelected(2) :
                                action.equalsIgnoreCase("weapon3") ? isSelected(3) :
                                        action.equalsIgnoreCase("extralife") && isSelected(4);
    }
}

