package com.map.alienfreeway;

public class Item {
    protected Position position;
    public Item(Position position) {
        this.position = position;
    }

    // position
    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}
