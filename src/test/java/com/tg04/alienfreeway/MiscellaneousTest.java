package com.tg04.alienfreeway;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MiscellaneousTest {

    @Test
    public void testGetName() {
        Miscellaneous miscellaneous = new Miscellaneous("FirstAidKit");
        assertEquals("FirstAidKit", miscellaneous.getName());
    }

    @Test
    public void testGetPrice() {
        Miscellaneous miscellaneous = new Miscellaneous("FirstAidKit");
        assertEquals(5, miscellaneous.getPrice());
    }

    @Test
    public void testGetPriceAmmunition() {
        Miscellaneous miscellaneous = new Miscellaneous("Ammunition");
        assertEquals(10, miscellaneous.getPrice());
    }

    @Test
    public void testGetPriceExtraLife() {
        Miscellaneous miscellaneous = new Miscellaneous("ExtraLife");
        assertEquals(15, miscellaneous.getPrice());
    }

}