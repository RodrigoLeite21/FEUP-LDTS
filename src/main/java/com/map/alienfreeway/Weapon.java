package com.map.alienfreeway;


public class Weapon {
    private int damage;
    private int price;
    private String name;
    private String bulletSymbol;
    private boolean isBarrier;
    private int barrierDuration;
    private Limit barrier;

    public Weapon(String name) {
        this.name = name;
        switch (name) {
            case "Default":
                this.damage = 1;
                this.price = 1;
                this.bulletSymbol = "*";
                this.isBarrier = false;
                break;
            case "Shotgun":
                this.damage = 3;
                this.price = 10;
                this.bulletSymbol = "*";
                this.isBarrier = false;
                break;
            case "Machinegun":
                this.damage = 6;
                this.price = 25;
                this.bulletSymbol = "*";
                this.isBarrier = false;
                break;
            case "RocketLauncher":
                this.damage = 8;
                this.price = 35;
                this.bulletSymbol = "*";
                this.isBarrier = false;
                break;
            case "LaserCannon":
                this.damage = 10;
                this.price = 45;
                this.bulletSymbol = "*";
                this.isBarrier = false;
                break;
            case "BarrierGun":
                this.damage = 0;
                this.price = 50;
                this.bulletSymbol = "#";
                this.isBarrier = true;
                this.barrierDuration = 3;
                Position position = new Position(0, 0);
                this.barrier = new Limit(position);
                break;
            default:
                throw new IllegalArgumentException("Invalid weapon name");
        }
    }

    // Getters and setters
    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBulletSymbol() {
        return bulletSymbol;
    }

    public void setBulletSymbol(String bulletSymbol) {
        this.bulletSymbol = bulletSymbol;
    }

    public boolean isBarrier() {
        return isBarrier;
    }

    public void setBarrier(boolean barrier) {
        isBarrier = barrier;
    }

    public int getBarrierDuration() {
        return barrierDuration;
    }

    public void setBarrierDuration(int barrierDuration) {
        this.barrierDuration = barrierDuration;
    }

    public String getSymbol() {
        return bulletSymbol;
    }
}