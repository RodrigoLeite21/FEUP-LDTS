package com.tg04.alienfreewaytesting.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.controller.game.RoadController;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.states.GameOverState;
import com.tg04.alienfreeway.states.MidGameMenuState;
import com.tg04.alienfreeway.viewer.game.RoadElementsViewer;
import com.tg04.alienfreeway.viewer.game.RoadViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

class RoadControllerTest {
    private Road mockRoad;
    private Game mockGame;
    private GUI mockGUI;
    private Player mockPlayer;
    private RoadController roadController;

    @BeforeEach
    void setUp() {
        mockRoad = mock(Road.class);
        mockGame = mock(Game.class);
        mockGUI = mock(GUI.class);
        mockPlayer = mock(Player.class);

        when(mockRoad.getPlayer()).thenReturn(mockPlayer);
        when(mockPlayer.getHealth()).thenReturn(10);

        // Instantiate RoadController with actual sub-controllers (cannot inject mocks directly)
        roadController = new RoadController(mockRoad);
    }

    @Test
    void testStepGameOverState() throws IOException {
        when(mockPlayer.getHealth()).thenReturn(0);

        roadController.step(mockGame, GUI.ACTION.NONE, 1000);

        verify(mockGame, times(1)).setState(isA(GameOverState.class));
    }

    @Test
    void testStepMidGameMenuState() throws IOException {
        roadController.step(mockGame, GUI.ACTION.PAUSE, 1000);

        verify(mockGame, times(1)).setState(isA(MidGameMenuState.class));
    }

    @Test
    void testRenderTriggersViewers() throws IOException {
        // Perform the render action
        roadController.render(mockGUI);

        // Verify that GUI's clear method is called once
        verify(mockGUI, times(1)).clear();

        // Verify that GUI's refresh method is called at least once
        verify(mockGUI, atLeastOnce()).refresh();
    }

    @Test
    void testStepTriggersControllers() throws IOException {
        // Using spies on Player to simulate sub-controller behavior
        Player playerSpy = spy(mockPlayer);
        when(mockRoad.getPlayer()).thenReturn(playerSpy);

        // Call step to test that no exceptions occur
        roadController.step(mockGame, GUI.ACTION.NONE, 1000);

        // Assert that the method works (manually check functionality of sub-controllers indirectly)
        verify(playerSpy, atLeast(1)).getHealth(); // This ensures player logic is accessed
    }
}
