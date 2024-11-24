package com.map.alienfreeway;

public class Miscellaneous {
    private String name;
    private int price; // FirstAidKit , Ammunition, ExtraLife

    public Miscellaneous(String name) {
        this.name = name;
        switch(name) {
            case "FirstAidKit":
                this.price = 5;
                break;
            case "Ammunition":
                this.price = 10;
                break;
            case "ExtraLife":
                this.price = 15;
                break;
        }
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }


}
