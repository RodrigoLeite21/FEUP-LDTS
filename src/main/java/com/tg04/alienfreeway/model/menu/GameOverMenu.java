package com.tg04.alienfreeway.model.menu;

import java.util.Arrays;

public class GameOverMenu extends Menu {
    public GameOverMenu() {
        super(Arrays.asList("Use Extra Life", "Restart", "Quit"));
    }

    public boolean isSelectedSpecific(String action) {
        return switch (action.toLowerCase()) {
            case "use extra life" -> isSelected(0);
            case "restart" -> isSelected(1);
            case "quit" -> isSelected(2);
            default -> false;
        };
    }
}
