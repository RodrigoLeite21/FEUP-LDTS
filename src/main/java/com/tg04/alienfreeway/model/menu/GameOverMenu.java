package com.tg04.alienfreeway.model.menu;

import java.util.Arrays;

public class GameOverMenu extends Menu {
    public GameOverMenu() {
        super(Arrays.asList("Use Extra Life", "Restart", "Quit"));
    }

    @Override
    public boolean isSelectedSpecific(String action) {
        switch (action.toLowerCase()) {
            case "use extra life": return isSelected(0);
            case "restart": return isSelected(1);
            case "quit": return isSelected(2);
            default: return false;
        }
    }
}
