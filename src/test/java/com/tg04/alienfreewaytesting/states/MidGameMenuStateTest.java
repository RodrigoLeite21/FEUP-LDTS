package com.tg04.alienfreewaytesting.states;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.controller.menu.MidGameMenuController;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.states.MidGameMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class MidGameMenuStateTest {
    private Game game;
    private GUI gui;
    private Player player;
    private MidGameMenuController midGameMenuController;
    private MidGameMenuState midGameMenuState;

    @BeforeEach
    public void setUp() {
        // Mock dependencies
        game = mock(Game.class);
        gui = mock(GUI.class);
        player = mock(Player.class);
        midGameMenuController = mock(MidGameMenuController.class);

        // Inject mocked controller into MidGameMenuState
        midGameMenuState = new MidGameMenuState(midGameMenuController);
    }

    @Test
    public void testStepCallsControllerMethods() throws IOException {
        // Mock GUI behavior
        when(gui.getNextAction()).thenReturn(GUI.ACTION.SELECT);

        // Call the step method
        midGameMenuState.step(game, gui, 1000);

        // Verify interactions
        verify(gui).getNextAction();
        verify(gui).clear();

        // Verify controller methods are invoked
        verify(midGameMenuController).step(game, GUI.ACTION.SELECT, 1000);
        verify(midGameMenuController).render(gui);
    }

    @Test
    public void testActionHandledCorrectly() throws IOException {
        // Mock GUI behavior for UP action
        when(gui.getNextAction()).thenReturn(GUI.ACTION.UP);

        // Call the step method
        midGameMenuState.step(game, gui, 1000);

        // Verify action is handled by controller
        verify(gui).getNextAction();
        verify(midGameMenuController).step(game, GUI.ACTION.UP, 1000);
        verify(midGameMenuController).render(gui);
    }

    @Test
    public void testNoExtraInteractions() throws IOException {
        // Mock no action to be taken
        when(gui.getNextAction()).thenReturn(GUI.ACTION.NONE);

        // Call the step method
        midGameMenuState.step(game, gui, 1000);

        // Verify key interactions
        verify(gui).getNextAction();
        verify(gui).clear();
        verify(midGameMenuController).step(game, GUI.ACTION.NONE, 1000);
        verify(midGameMenuController).render(gui);

        // Ensure no unexpected interactions
        verifyNoMoreInteractions(gui, midGameMenuController);
    }
}
