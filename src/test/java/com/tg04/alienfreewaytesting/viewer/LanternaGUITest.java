package com.tg04.alienfreewaytesting.viewer;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.tg04.alienfreeway.gui.LanternaGUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.PowerUpType;
import com.tg04.alienfreeway.model.game.elements.ShotType;
import com.tg04.alienfreeway.model.game.elements.enemies.BasicEnemy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class LanternaGUITest {

    private Screen screen;
    private TextGraphics textGraphics;
    private LanternaGUI gui;

    @BeforeEach
    public void setUp() throws Exception {
        screen = mock(Screen.class);
        textGraphics = mock(TextGraphics.class);

        when(screen.newTextGraphics()).thenReturn(textGraphics);
        when(screen.getTerminalSize()).thenReturn(new TerminalSize(80, 24));
        gui = new LanternaGUI(screen);
    }

    @Test
    public void testDrawPlayer() {
        gui.drawPlayer(new Position(10, 5));

        verify(textGraphics).setForegroundColor(TextColor.Factory.fromString("#FFD700"));
        verify(textGraphics).putString(10, 5, ">8]");
    }

    @Test
    public void testDrawEnemy() {
        BasicEnemy enemy = new BasicEnemy(15, 10);
        gui.drawEnemy(new Position(15, 10), enemy);

        verify(textGraphics).setForegroundColor(TextColor.Factory.fromString("#FF0000")); // Color for BasicEnemy
        verify(textGraphics).putString(15, 10, "@"); // Symbol for BasicEnemy
    }

    @Test
    public void testDrawText() {
        gui.drawText(new Position(5, 5), "Hello World", "#FFFFFF");

        verify(textGraphics).setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
        verify(textGraphics).putString(5, 5, "Hello World");
    }

    @Test
    public void testDrawBackground() {
        gui.drawBackground(80, 24, 10, 500, "LASER", 2000, true);

        verify(textGraphics).putString(5, 1, "Health: 10");
        verify(textGraphics).putString(22, 1, "Wallet: 500");
        verify(textGraphics).putString(40, 1, "Weapon: LASER");
        verify(textGraphics).putString(62, 1, "Score: 2000");
        verify(textGraphics).putString(58, 22, "Extra Life: Activated"); // Assuming height is 24
    }

    @Test
    public void testDrawPowerUp() {
        gui.drawPowerUp(new Position(3, 3), PowerUpType.HEAL);

        verify(textGraphics).setForegroundColor(TextColor.Factory.fromString("#FF0000")); // Color for HEAL
        verify(textGraphics).putString(3, 3, "HEAL");
    }

    @Test
    public void testDrawShot() {
        gui.drawShot(new Position(7, 8), ShotType.MISSILE);

        verify(textGraphics).setForegroundColor(TextColor.Factory.fromString("#FF4500")); // Color for MISSILE
        verify(textGraphics).putString(7, 8, ">");
    }

    @Test
    public void testClear() {
        gui.clear();

        verify(screen).clear();
    }

    @Test
    public void testRefresh() throws IOException {
        gui.refresh();

        verify(screen).refresh();
    }

    @Test
    public void testClose() throws IOException {
        gui.close();

        verify(screen).close();
    }
}
