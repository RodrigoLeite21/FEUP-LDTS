package com.tg04.alienfreeway.model.game.elements;

public class Player extends Element {
    private int health;
    private int wallet;

    private boolean extra_life = false;

    private boolean doubleShotSpeed = false;
    private boolean temporaryImmunity = false;
    private boolean doubleMoney = false;
    private boolean slowEnemies = false; // New flag for slowing enemies

    private int doubleShotTimer = 0;
    private int immunityTimer = 0;
    private int doubleMoneyTimer = 0;
    private int slowEnemiesTimer = 0;

    private int score;


    public Player(int x, int y) {
        super(x, y);
        this.health = 1;
        this.wallet = 0;
        this.score = 0;
    }

    public int getScore(){
        return score;
    }

    public void setScore(int highScore){
        this.score = highScore;
    }


    public void decreaseHealth(int damage) {
        if (!temporaryImmunity) {
            this.health -= damage;
            if (this.health <= 0) {
                this.health = 0; // Clamp health to 0
            }
        }
        System.out.println("Player health decreased by " + damage + ". Current health: " + this.health);
    }


    private ShotType currentShotType = ShotType.BULLET;

    public String getCurrentShotType() {
        if(currentShotType == ShotType.BULLET) {
            return "BULLET";
        } else if(currentShotType == ShotType.MISSILE) {
            return "MISSILE";
        } else if(currentShotType == ShotType.LASER) {
            return "LASER";
        } else {
            return "POWER_SHOT";
        }
    }

    public void setShotType(ShotType newShotType) {
        this.currentShotType = newShotType;
    }

    public Shots shoot() {
        if (doubleShotSpeed) {
            return new Shots(getPosition().getX() + 2, getPosition().getY(), currentShotType);
        }
        return new Shots(getPosition().getX() + 1, getPosition().getY(), currentShotType);
    }

    public int getHealth() {
        return this.health;
    }

    public int getWallet() {
        return wallet;
    }

    public void addWallet(int amount) {
        if (doubleMoney) {
            this.wallet += amount * 2;
            System.out.println("DOUBLE MONEY: Wallet increased by " + (amount * 2) + ". Current wallet: " + this.wallet);
        } else {
            this.wallet += amount;
            System.out.println("Wallet increased by " + amount + ". Current wallet: " + this.wallet);
        }
    }


    public void deductWallet(int x) {
        this.wallet -= x;
    }

    public void buyExtraLife() {
        this.extra_life = true;
    }

    public void useExtraLife() {
        this.extra_life = false;
    }

    public boolean hasExtraLife() {
        return this.extra_life;
    }

    // PowerUp Activation Methods
    public void activatePowerUp(PowerUpType type, int duration) {
        switch (type) {
            case DOUBLE_SHOT_SPEED:
                doubleShotSpeed = true;
                doubleShotTimer = duration;
                break;
            case TEMPORARY_IMMUNITY:
                temporaryImmunity = true;
                immunityTimer = duration;
                break;
            case DOUBLE_MONEY:
                doubleMoney = true;
                doubleMoneyTimer = duration;
                break;
            case SLOW_ENEMIES:
                slowEnemies = true;
                slowEnemiesTimer = duration;
                break;
            case FULL_HEALTH:
                this.health = 10; // Restore full health
                break;
        }
    }

    public void updatePowerUpTimers() {
        if (doubleShotSpeed) {
            if (--doubleShotTimer <= 0) {
                doubleShotSpeed = false;
                System.out.println("DOUBLE SHOT SPEED expired.");
            }
        }
        if (temporaryImmunity) {
            if (--immunityTimer <= 0) {
                temporaryImmunity = false;
                System.out.println("TEMPORARY IMMUNITY expired.");
            }
        }
        if (doubleMoney) {
            if (--doubleMoneyTimer <= 0) {
                doubleMoney = false;
                System.out.println("DOUBLE MONEY expired.");
            }
        }
        if (slowEnemies) {
            if (--slowEnemiesTimer <= 0) {
                slowEnemies = false;
                System.out.println("SLOW ENEMIES expired.");
            }
        }
    }



    public boolean hasDoubleShotSpeed() {
        return doubleShotSpeed;
    }

    public boolean hasTemporaryImmunity() {
        return temporaryImmunity;
    }

    public boolean hasDoubleMoney() {
        return doubleMoney;
    }

    public boolean hasSlowEnemies() {
        return slowEnemies;
    }

    public void setHealth(int health) {
        this.health = Math.min(10, health);
        System.out.println("Player Health: " + this.health);
    }
}