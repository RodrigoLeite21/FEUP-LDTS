package com.tg04.alienfreeway;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerTest {

    private Player player;

    @BeforeEach
    public void setup() {
        Position position = new Position(0, 0);
        Weapon weapon = new Weapon("Default");
        player = new Player(position, 100, weapon);
    }

    @Test
    public void testPlayerCreation() {
        assertEquals(0, player.getScore());
        assertEquals(0, player.getWallet());
        assertEquals(0, player.getWeapons().size());
    }

    @Test
    public void testUpScore() {
        player.UpScore(100);
        assertEquals(100, player.getScore());
    }

    @Test
    public void testUpWallet() {
        player.upWallet(100);
        assertEquals(100, player.getWallet());
    }

    @Test
    public void testAddWeapon() {
        Weapon newWeapon = new Weapon("Shotgun");
        player.addWeapon(newWeapon);
        assertEquals(1, player.getWeapons().size());
    }

    @Test
    public void testRemoveWeapon() {
        player.addWeapon(new Weapon("Default"));
        player.removeWeapon(player.getWeapons().get(0));
        assertEquals(0, player.getWeapons().size());
    }
}