package com.map.alienfreeway;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EnemyTest {
    @Test
    public void testSetHealth() {
        Enemy enemy = new Enemy(new Position(0, 0), 100, new Weapon("Shotgun"));
        enemy.setHealth(50);
        assertEquals(50, enemy.getHealth());
    }
}
