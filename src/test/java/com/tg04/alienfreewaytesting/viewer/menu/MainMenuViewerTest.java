package com.tg04.alienfreewaytesting.viewer.menu;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.menu.Menu;
import com.tg04.alienfreeway.viewer.menu.MainMenuViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class MainMenuViewerTest {

    private GUI gui;
    private Menu menu;
    private MainMenuViewer mainMenuViewer;

    @BeforeEach
    public void setUp() {
        gui = mock(GUI.class);

        // Mock Menu
        menu = mock(Menu.class);
        when(menu.getNumberEntries()).thenReturn(2);
        when(menu.getEntry(0)).thenReturn("Play");
        when(menu.getEntry(1)).thenReturn("Quit");
        when(menu.isSelected(0)).thenReturn(true);
        when(menu.isSelected(1)).thenReturn(false);

        // Instantiate MainMenuViewer with the mocked menu
        mainMenuViewer = new MainMenuViewer(menu);
    }

    @Test
    public void testDrawTitle() {
        mainMenuViewer.drawElements(gui);

        // Verify the title is drawn with the correct position and colors
        verify(gui).drawTitleWithHighlight(new Position(30, 7), "[ ALIEN FREE WAY ]", "#FFFFFF", "#FF0000");
    }

    @Test
    public void testDrawOptions() {
        mainMenuViewer.drawElements(gui);

        // Verify the title is drawn with the correct position and colors
        verify(gui).drawTitleWithHighlight(eq(new Position(30, 7)), eq("[ ALIEN FREE WAY ]"), eq("#FFFFFF"), eq("#FF0000"));

        // Verify each menu option is drawn correctly
        verify(gui).drawText(eq(new Position(34, 10)), eq("-> Play"), eq("#FFDD00")); // Selected option
        verify(gui).drawText(eq(new Position(34, 12)), eq("   Quit"), eq("#AAAAAA")); // Not selected option

        // Ensure no additional interactions with GUI
        verifyNoMoreInteractions(gui);
    }



}
