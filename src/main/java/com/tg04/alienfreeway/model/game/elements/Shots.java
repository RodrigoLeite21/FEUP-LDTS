package com.tg04.alienfreeway.model.game.elements;

public class Shots extends Element{
    private int damage;
    private String name;
    private int speed;
    public Shots(int x, int y, String name) {
        super(x, y);
        this.name = name;
        if(name.equals("Bullet")) {
            this.damage = 1;
            this.speed = 2;
        }
        else {
            this.damage = 2;
            this.speed = 1;
        }
    }
}
