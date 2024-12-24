package com.tg04.alienfreewaytesting.viewer.game;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.viewer.game.BackgroundViewer;
import com.tg04.alienfreeway.viewer.game.RoadViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class RoadViewerTest {
    private GUI gui;
    private Road road;
    private BackgroundViewer backgroundViewer;
    private RoadViewer roadViewer;

    @BeforeEach
    public void setUp() {
        gui = mock(GUI.class);
        road = mock(Road.class);
        backgroundViewer = mock(BackgroundViewer.class);

        roadViewer = new RoadViewer(road) {
            @Override
            protected void drawElements(GUI gui) throws IOException {
                verify(backgroundViewer).draw(gui);
            }
        };
    }

    @Test
    public void testDrawElements() throws IOException {
        roadViewer.draw(gui);
        verify(backgroundViewer).draw(gui);
    }
}