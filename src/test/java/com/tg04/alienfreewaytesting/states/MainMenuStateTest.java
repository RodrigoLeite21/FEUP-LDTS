package com.tg04.alienfreewaytesting.states;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.states.MainMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class MainMenuStateTest {
    private Game game;
    private GUI gui;
    private MainMenuState mainMenuState;

    @BeforeEach
    public void setUp() {
        // Mock dependencies
        game = mock(Game.class);
        gui = mock(GUI.class);

        // Initialize MainMenuState
        mainMenuState = new MainMenuState();
    }

    @Test
    public void testStepHandlesUpAction() throws IOException {
        // Mock GUI interaction
        when(gui.getNextAction()).thenReturn(GUI.ACTION.UP);

        // Call the step method
        mainMenuState.step(game, gui, 1000);

        // Verify GUI interactions from MainMenuController.render
        verify(gui).getNextAction();
        verify(gui).drawTitleWithHighlight(any(), eq("[ ALIEN FREE WAY ]"), any(), any()); // Updated to match actual title
        verify(gui, atLeastOnce()).drawText(any(), any(), any());
        verify(gui).refresh();

        // Ensure no unexpected interactions occur
        verifyNoMoreInteractions(gui);
    }
}
