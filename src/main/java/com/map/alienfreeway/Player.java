package com.map.alienfreeway;

import java.util.ArrayList;

public class Player {
    private int health;
    private int shield;
    private int score;
    private int wallet;
    private ArrayList<Weapon> weapons;
    private Position position;
    private Weapon current_weapon;

    public Player(){
        this.health = 100;
        this.shield = 0;
        this.score = 0;
        this.wallet = 0;
        this.weapons = new ArrayList<>();
        this.position = new Position();
        this.current_weapon = new Weapon("default");
    }

    /*Get values*/

    public int getHealth(){
        return health;
    }

    public int getShield(){
        return shield;
    }

    public int getScore(){
        return score;
    }

    public int getWallet(){
        return wallet;
    }

    public ArrayList<Weapon> getWeapons(){
        return weapons;
    }

    public Weapon getcurrentWeapon(){
        return current_weapon;
    }

    public Position getPosition(){
        return position;
    }


    /* Update */

    public void upHealth(int health){
        this.health = health;
    }

    public void upShield(int shield){
        this.shield = shield;
    }

    public void upScore(int score){
        this.score = score;
    }

    public void addWeapon(Weapon weapon){
        this.weapons.add(weapon);
    }

    public void removeWeapon(Weapon weapon){
        this.weapons.remove(weapon);
    }



    public void setWeapons(ArrayList<Weapon> weapons){
        this.weapons = weapons;
    }

    public void upPosition(Position position){
        this.position = position;
    }

    public void takeDamage(int damage){
        if(this.shield > 0){
            this.shield -= damage;
        }else{
            this.health -= damage;
        }
    }

    public void upWallet(int wallet){
        this.wallet = wallet;
    }

    public void upCurrentWeapon(Weapon weapon){
        this.current_weapon = weapon;
    }

    /* o update da arma atual vem por input de numeros do teclado */


}
