package com.map.alienfreeway;

import java.util.ArrayList;
import java.util.List;

public class Road {
    private int width;
    private int height;
    private Player player;
    private List<Weapon> weapons;
    private ArrayList<Enemy> enemys; ;
    private ArrayList<Boss> bosses;
    private ArrayList<Limit> limits;

    public Road(int width, int height, Player player) {
        this.width = width;
        this.height = height;
        this.player = player;
        this.weapons = new ArrayList<Weapon>();
        this.enemys = new ArrayList<Enemy>();
        this.limits = new ArrayList<Limit>();
        this.bosses = new ArrayList<Boss>();
    }




}
