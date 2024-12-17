package com.tg04.alienfreeway.model.menu;

import java.util.Arrays;

public class MidGameMenu extends Menu {
    public MidGameMenu() {
        super(Arrays.asList("Resume", "Shop", "Restart", "Quit"));
    }

    @Override
    public boolean isSelectedSpecific(String action) {
        switch (action.toLowerCase()) {
            case "resume": return isSelected(0);
            case "shop": return isSelected(1);
            case "restart": return isSelected(2);
            case "quit": return isSelected(3);
            default: return false;
        }
    }
}
