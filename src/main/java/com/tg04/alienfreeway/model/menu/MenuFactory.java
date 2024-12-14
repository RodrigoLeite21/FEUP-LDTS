package com.tg04.alienfreeway.model.menu;

public class MenuFactory {
    public static Menu createMenu(String type) {
        switch (type.toLowerCase()) {
            case "main": return new MainMenu();
            case "midgame": return new MidGameMenu();
            case "shop": return new ShopMenu();
            case "gameover": return new GameOverMenu();
            default: throw new IllegalArgumentException("Unknown menu type: " + type);
        }
    }
}
