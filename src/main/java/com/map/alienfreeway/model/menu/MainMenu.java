package com.map.alienfreeway.model.menu;

import java.util.Arrays;

class MainMenu extends Menu {
    public MainMenu() {
        super(Arrays.asList("Play", "Quit"));
    }

    @Override
    public boolean isSelectedSpecific(String action) {
        if (action.equalsIgnoreCase("Play")) {
            return isSelected(0);
        } else if (action.equalsIgnoreCase("Quit")) {
            return isSelected(1);
        }
        return false;
    }
}
