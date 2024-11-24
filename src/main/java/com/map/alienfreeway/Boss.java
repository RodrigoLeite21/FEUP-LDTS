package com.map.alienfreeway;


import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.io.IOException;

public class Boss extends Unit {
    private Weapon special_weapon;

    public Boss(Position position, int health, Weapon weapon, Weapon special_weapon) {
        super(position, health, weapon);
        this.special_weapon = special_weapon;
    }

    @Override
    public void draw(TextGraphics graphics) throws IOException {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFF33"));
        graphics.enableModifiers(SGR.BOLD);
        graphics.putString(new TerminalPosition(position.getX(), position.getY()), "B");
    }

    // special_weapon
    public Weapon getSpecial_weapon() {
        return special_weapon;
    }


}
