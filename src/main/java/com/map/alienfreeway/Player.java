package com.map.alienfreeway;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.io.IOException;
import java.util.ArrayList;

public class  Player extends Element{
    private int score;
    private int wallet;
    private ArrayList<Weapon> weapons;

    public Player(Position position, int health, Weapon weapon) {
        super(position, health,  weapon);
        this.score = 0;
        this.wallet = 0;
        this.weapons = new ArrayList<Weapon>();
    }

    //score

    public int getScore(){
        return score;
    }

    public void UpScore(int score){
        this.score = score;
    }

    //wallet

    public int getWallet(){
        return wallet;
    }

    public void upWallet(int wallet){
        this.wallet = wallet;
    }

    //guns

    public ArrayList<Weapon> getWeapons(){
        return weapons;
    }

    /* Update */

    public void addWeapon(Weapon weapon){
        this.weapons.add(weapon);
    }

    public void removeWeapon(Weapon weapon){
        this.weapons.remove(weapon);
    }


    public void setWeapons(ArrayList<Weapon> weapons){
        this.weapons = weapons;
    }


    @Override
    public void draw(TextGraphics graphics) throws IOException {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFF33"));
        graphics.enableModifiers(SGR.BOLD);
        graphics.putString(new TerminalPosition(position.getX(), position.getY()), "?");
    }

    /* o update da arma atual vem por input de numeros do teclado */


}
