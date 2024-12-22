package com.tg04.alienfreewaytesting.states;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.states.GameState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class GameStateTest {
    private Game game;
    private GUI gui;
    private GameState gameState;

    @BeforeEach
    public void setUp() {
        game = mock(Game.class);
        gui = mock(GUI.class);

        // Create GameState instance
        gameState = new GameState();
    }

    @Test
    public void testGameStateStep() throws IOException {
        // Mock GUI behavior
        when(gui.getNextAction()).thenReturn(GUI.ACTION.UP);

        // Call the step method
        gameState.step(game, gui, 1000);

        // Verify interactions with the GUI
        verify(gui).getNextAction();

        // Verify specific rendering calls are made
        verify(gui, atLeastOnce()).clear();
        verify(gui, atLeastOnce()).refresh();

    }
}
