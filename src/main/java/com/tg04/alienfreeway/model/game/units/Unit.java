package com.tg04.alienfreeway.model.game.units;

import com.tg04.alienfreeway.model.Position;

public class Unit {
    private Position position;

    public Unit(int x, int y) {
        this.position = new Position(x, y);
    }

    public Position getPosition() {
        return this.position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}