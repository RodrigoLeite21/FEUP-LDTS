package com.tg04.alienfreeway;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EnemyTest {
    private Enemy enemy;
    private Position position;
    private int health;
    private Weapon weapon;
    @BeforeEach
    public void setUp() {
        position = new Position(0, 0);
        health = 100;
        weapon = new Weapon("Shotgun");
        enemy = new Enemy(position, health, weapon);
    }
    @Test
    public void testSetHealth() {
        enemy.setHealth(50);
        assertEquals(50, enemy.getHealth());
    }

    @Test
    public void testSetWeapon() {
        enemy.setWeapon(weapon);
        assertEquals(weapon, enemy.getWeapon());
    }

    @Test
    public void testSetPosition() {
        enemy.setPosition(position);
        assertEquals(position, enemy.getPosition());
    }

    @Test
    public void testGetHealth() {
        assertEquals(100, enemy.getHealth());
    }
}
