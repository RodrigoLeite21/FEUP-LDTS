package com.tg04.alienfreeway.controller.menu;

import java.util.Arrays;

class GameOverMenu extends Menu {
    public GameOverMenu() {
        super(Arrays.asList("Play Again", "Use Extra Life", "Quit"));
    }

    @Override
    public boolean isSelectedSpecific(String action) {
        switch (action.toLowerCase()) {
            case "play again":
                return isSelected(0);
            case "use extra life":
                return isSelected(1);
            case "quit":
                return isSelected(2);
            default:
                return false;
        }
    }
}
