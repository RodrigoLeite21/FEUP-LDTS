package com.map.alienfreeway;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class BulletTest {
    @Test
    public void testBulletCreation() {
        Position position = new Position(0, 0);
        Weapon weapon = new Weapon("Default");
        Bullet bullet = new Bullet(position, weapon);
        assertNotNull(bullet);
    }
}
