package com.tg04.alienfreeway;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class BulletTest {
    private Position position;
    private Bullet bullet;
    private Weapon weapon;
    @BeforeEach
    public void setup() {
        position = new Position(0, 0);
        weapon = new Weapon("Default");
        bullet = new Bullet(position, weapon);
    }

    @Test
    public void testBulletCreation() {
        assertNotNull(bullet);
    }
}
