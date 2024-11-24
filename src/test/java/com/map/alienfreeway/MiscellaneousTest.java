package com.map.alienfreeway;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MiscellaneousTest {

    @Test
    public void testGetName() {
        Miscellaneous miscellaneous = new Miscellaneous("FirstAidKit", 0);
        assertEquals("FirstAidKit", miscellaneous.getName());
    }

    @Test
    public void testGetPrice() {
        Miscellaneous miscellaneous = new Miscellaneous("FirstAidKit", 0);
        assertEquals(5, miscellaneous.getPrice());
    }

    @Test
    public void testGetPriceAmmunition() {
        Miscellaneous miscellaneous = new Miscellaneous("Ammunition", 0);
        assertEquals(10, miscellaneous.getPrice());
    }

    @Test
    public void testGetPriceExtraLife() {
        Miscellaneous miscellaneous = new Miscellaneous("ExtraLife", 0);
        assertEquals(15, miscellaneous.getPrice());
    }
}