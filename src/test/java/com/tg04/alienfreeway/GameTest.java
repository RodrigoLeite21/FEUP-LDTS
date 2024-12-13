package com.tg04.alienfreeway;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class GameTest {
    Game game;
    @BeforeEach
    public void setUp() throws IOException {
        game = new Game();

        game.run();
    }

    @AfterEach
    public void tearDown() throws IOException {
        game.screen.close();
    }

    @Test
    public void testDimensions() {
        assertEquals(80, game.screen.getTerminalSize().getColumns());
        assertEquals(20, game.screen.getTerminalSize().getRows());
    }
}
