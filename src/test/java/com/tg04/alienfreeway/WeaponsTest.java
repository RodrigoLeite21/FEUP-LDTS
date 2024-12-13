package com.tg04.alienfreeway;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class WeaponsTest {

    @Test
    public void testDefaultWeapon() {
        Weapon weapon = new Weapon("Default");
        assertEquals(1, weapon.getDamage());
        assertEquals(1, weapon.getPrice());
        assertEquals("*", weapon.getBulletSymbol());
        assertEquals(false, weapon.isBarrier());
    }

    @Test
    public void testShotgunWeapon() {
        Weapon weapon = new Weapon("Shotgun");
        assertEquals(3, weapon.getDamage());
        assertEquals(10, weapon.getPrice());
        assertEquals("*", weapon.getBulletSymbol());
        assertEquals(false, weapon.isBarrier());
    }

    @Test
    public void testMachinegunWeapon() {
        Weapon weapon = new Weapon("Machinegun");
        assertEquals(6, weapon.getDamage());
        assertEquals(25, weapon.getPrice());
        assertEquals("*", weapon.getBulletSymbol());
        assertEquals(false, weapon.isBarrier());
    }

    @Test
    public void testRocketLauncherWeapon() {
        Weapon weapon = new Weapon("RocketLauncher");
        assertEquals(8, weapon.getDamage());
        assertEquals(35, weapon.getPrice());
        assertEquals("*", weapon.getBulletSymbol());
        assertEquals(false, weapon.isBarrier());
    }

    @Test
    public void testLaserCannonWeapon() {
        Weapon weapon = new Weapon("LaserCannon");
        assertEquals(10, weapon.getDamage());
        assertEquals(45, weapon.getPrice());
        assertEquals("*", weapon.getBulletSymbol());
        assertEquals(false, weapon.isBarrier());
    }

    @Test
    public void testBarrierGunWeapon() {
        Weapon weapon = new Weapon("BarrierGun");
        assertEquals(0, weapon.getDamage());
        assertEquals(50, weapon.getPrice());
        assertEquals("#", weapon.getBulletSymbol());
        assertEquals(true, weapon.isBarrier());
        assertEquals(3, weapon.getBarrierDuration());
    }




}