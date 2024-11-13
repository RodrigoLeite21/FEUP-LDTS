package com.map.alienfreeway;

public class Level {
    private int monster_health_value;
    private Weapon monster_weapon;
    private int monster_score_value;

    public Level(int level){
        switch (level){
            case 1:
                this.monster_health_value = 50;
                this.monster_score_value = 50;
                // weapon
                break;
            case 2:
                this.monster_health_value = 100;
                this.monster_score_value = 100;
                break;
            case 3:
                this.monster_health_value = 150;
                this.monster_score_value = 100;
                break;
            case 4:
                this.monster_health_value = 200;
                this.monster_score_value = 150;
                break;
            case 5:
                this.monster_health_value = 250;
                this.monster_score_value = 150;
                break;
            case 6:
                this.monster_health_value = 300;
                this.monster_score_value = 200;
                break;
            case 7:
                this.monster_health_value = 350;
                this.monster_score_value = 200;
                break;
            case 8:
                this.monster_health_value = 400;
                this.monster_score_value = 400;
                break;
            case 9:
                this.monster_health_value = 450;
                this.monster_score_value = 500;
                break;
            case 10:
                this.monster_health_value = 500;
                this.monster_score_value = 1000;
                break;

            default:
                /* criar caso em que nível não existe*/

        }
    }


    public int get_monster_health() {
        return this.monster_health_value;
    }


    public int get_monster_score_value(){
        return this.monster_score_value;
    }


}
