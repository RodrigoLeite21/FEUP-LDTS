package com.map.alienfreeway;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class BossTest {
    private Position position;
    private int health;
    private Weapon weapon;
    private Weapon special_weapon;
    private Boss boss;
    @BeforeEach
    public void setUp() {

        position = new Position(0, 0);
        health = 100;
        weapon = new Weapon("Default");
        special_weapon = new Weapon("LaserCannon");
        this.boss = new Boss(position, health, weapon, special_weapon);
    }

    @Test
    public void testBossInitialization() {


        assertEquals(100, boss.getHealth());
        boss.takeDamage(90);
        assertEquals(10, boss.getHealth());

        assertEquals("LaserCannon", boss.getSpecial_weapon().getName());
        assertEquals("Default", boss.getWeapon().getName());

        assertEquals(0, boss.getPosition().getX());
        assertEquals(0, boss.getPosition().getY());
        boss.setPosition(new Position(1, 1));
        assertEquals(1, boss.getPosition().getX());
    }



}