package com.tg04.alienfreeway.model.menu;

import java.util.Arrays;

public class MidGameMenu extends Menu {
    public MidGameMenu() {
        super(Arrays.asList("Resume", "Restart", "Shop", "Quit"));
    }

    @Override
    public boolean isSelectedSpecific(String action) {
        switch (action.toLowerCase()) {
            case "resume": return isSelected(0);
            case "restart": return isSelected(1);
            case "shop": return isSelected(2);
            case "quit": return isSelected(3);
            default: return false;
        }
    }
}
