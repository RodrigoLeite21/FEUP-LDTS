package com.map.alienfreeway.model.menu;

import java.util.Arrays;

class MidGameMenu extends Menu {
    public MidGameMenu() {
        super(Arrays.asList("Resume", "Shop", "Quit"));
    }

    @Override
    public boolean isSelectedSpecific(String action) {
        switch (action.toLowerCase()) {
            case "resume":
                return isSelected(0);
            case "shop":
                return isSelected(1);
            case "quit":
                return isSelected(2);
            default:
                return false;
        }
    }
}
