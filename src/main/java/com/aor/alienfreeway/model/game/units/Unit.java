package com.aor.alienfreeway.model.game.units;

import com.aor.alienfreeway.model.Position;
import com.aor.alienfreeway.model.game.elements.Shots;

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