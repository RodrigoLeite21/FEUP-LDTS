package com.map.alienfreeway;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PositionTest {

    @Test
    public void testPositionCreation() {
        Position position = new Position(10, 20);
        assertEquals(10, position.getX());
        assertEquals(20, position.getY());
    }

    @Test
    public void testGetX() {
        Position position = new Position(10, 20);
        assertEquals(10, position.getX());
    }

    @Test
    public void testGetY() {
        Position position = new Position(10, 20);
        assertEquals(20, position.getY());
    }
}