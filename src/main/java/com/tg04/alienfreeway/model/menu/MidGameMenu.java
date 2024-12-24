package com.tg04.alienfreeway.model.menu;

import java.util.Arrays;

public class MidGameMenu extends Menu {
    public MidGameMenu() {
        super(Arrays.asList("Resume", "Shop", "Restart", "Quit"));
    }

    public boolean isSelectedSpecific(String action) {
        return switch (action.toLowerCase()) {
            case "resume" -> isSelected(0);
            case "shop" -> isSelected(1);
            case "restart" -> isSelected(2);
            case "quit" -> isSelected(3);
            default -> false;
        };
    }
}
