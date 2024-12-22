package com.tg04.alienfreewaytesting;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.LanternaGUI;
import com.tg04.alienfreeway.states.MainMenuState;
import com.tg04.alienfreeway.states.State;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GameTest {
    private Game game;
    private LanternaGUI mockGUI;

    @BeforeEach
    void setUp() throws Exception {
        mockGUI = mock(LanternaGUI.class);
        game = new Game(mockGUI); // Inject mocked GUI into Game
    }

    @Test
    void testSetStateUpdatesCorrectly() {
        State mockState = mock(State.class);
        game.setState(mockState);

        assertEquals(mockState, game.getState(), "State should update correctly.");
        assertTrue(game.getPreviousState() instanceof MainMenuState, "Previous state should initially be MainMenuState.");
    }

    @Test
    void testGeneralStateTransitions() {
        State firstState = mock(State.class);
        State secondState = mock(State.class);

        game.setState(firstState);
        assertEquals(firstState, game.getState(), "State should be set to the first state.");
        assertTrue(game.getPreviousState() instanceof MainMenuState, "Previous state should initially be MainMenuState.");

        game.setState(secondState);
        assertEquals(secondState, game.getState(), "State should transition to the second state.");
        assertEquals(firstState, game.getPreviousState(), "Previous state should now be the first state.");
    }

    @Test
    void testTransitionToNullState() {
        State mockState = mock(State.class);

        game.setState(mockState);
        assertEquals(mockState, game.getState(), "Initial state should be set.");

        game.setState(null);
        assertNull(game.getState(), "State should be null after setting a null state.");
        assertEquals(mockState, game.getPreviousState(), "Previous state should remain the last valid state.");
    }

    @Test
    void testMultipleTransitions() {
        State state1 = mock(State.class);
        State state2 = mock(State.class);
        State state3 = mock(State.class);

        game.setState(state1);
        assertEquals(state1, game.getState(), "State should be set to state1.");
        assertTrue(game.getPreviousState() instanceof MainMenuState, "Previous state should initially be MainMenuState.");

        game.setState(state2);
        assertEquals(state2, game.getState(), "State should transition to state2.");
        assertEquals(state1, game.getPreviousState(), "Previous state should now be state1.");

        game.setState(state3);
        assertEquals(state3, game.getState(), "State should transition to state3.");
        assertEquals(state2, game.getPreviousState(), "Previous state should now be state2.");
    }

    @Test
    void testGUIResourceManagement() throws Exception {
        State mockState = mock(State.class);
        game.setState(mockState);

        // Start the game in a separate thread
        Thread gameThread = new Thread(() -> {
            try {
                game.start();
            } catch (IOException ignored) {
            }
        });

        gameThread.start();

        // Allow the game loop to run briefly
        Thread.sleep(100);

        // Stop the game
        game.setState(null);
        gameThread.join();

        // Verify GUI close() is called exactly once
        verify(mockGUI, times(1)).close();

        // Ensure no lingering game loop or threads
        assertNull(game.getState(), "Game state should be null after termination.");
    }


    @Test
    void testStateStepCalledDuringGameLoop() throws Exception {
        State mockState = mock(State.class);
        game.setState(mockState); // Set the mocked state in the game

        // Start the game in a separate thread
        Thread gameThread = new Thread(() -> {
            try {
                game.start();
            } catch (IOException ignored) {
            }
        });

        gameThread.start();

        // Allow some time for the game loop to run
        Thread.sleep(200); // Increased sleep time to ensure the loop executes

        // Verify the state's step method was called at least once
        verify(mockState, atLeastOnce()).step(eq(game), eq(mockGUI), anyLong());

        // Stop the game and wait for the thread to terminate
        game.setState(null);
        gameThread.join();
    }


    @Test
    void testStartEndsWhenStateIsNull() throws Exception {
        State mockState = mock(State.class);
        game.setState(mockState);

        Thread gameThread = new Thread(() -> {
            try {
                game.start();
            } catch (IOException ignored) {
            }
        });

        gameThread.start();

        // Allow some time for the game loop to run
        Thread.sleep(100);
        game.setState(null); // Stop the game

        gameThread.join();
        assertNull(game.getState(), "Game state should be null after termination.");
    }
}
