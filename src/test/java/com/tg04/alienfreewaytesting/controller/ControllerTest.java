package com.tg04.alienfreewaytesting.controller;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.controller.Controller;
import com.tg04.alienfreeway.gui.GUI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class ControllerTest {

    private Game mockGame;
    private GUI mockGUI;
    private Controller<String> controller;

    // Concrete implementation of Controller for testing purposes
    private static class TestController extends Controller<String> {
        public TestController(String model) {
            super(model);
        }

        @Override
        public void render(GUI gui) throws IOException {
            gui.drawText(null, "Rendering: " + getModel(), "#FFFFFF");
        }

        @Override
        public void step(Game game, GUI.ACTION action, long time) throws IOException {
            if (action == GUI.ACTION.UP) {
                game.setState(null); // Simulate state change on UP action
            }
        }
    }

    @BeforeEach
    void setUp() {
        mockGame = mock(Game.class);
        mockGUI = mock(GUI.class);
        controller = new TestController("TestModel");
    }

    @Test
    void testGetModel() {
        // Verify the model is correctly returned
        assertEquals("TestModel", controller.getModel());
    }

    @Test
    void testRenderCallsGui() throws IOException {
        // Call render and verify GUI interaction
        controller.render(mockGUI);

        verify(mockGUI, times(1)).drawText(null, "Rendering: TestModel", "#FFFFFF");
    }

    @Test
    void testStepChangesGameState() throws IOException {
        // Simulate UP action
        controller.step(mockGame, GUI.ACTION.UP, 100);

        // Verify the game state changes
        verify(mockGame, times(1)).setState(null);
    }

    @Test
    void testStepNoAction() throws IOException {
        // Simulate NONE action
        controller.step(mockGame, GUI.ACTION.NONE, 100);

        // Verify no state changes
        verify(mockGame, never()).setState(any());
    }
}
