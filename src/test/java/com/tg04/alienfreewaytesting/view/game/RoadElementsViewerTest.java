package com.tg04.alienfreewaytesting.view.game;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.*;
import com.tg04.alienfreeway.model.game.elements.enemies.HealingEnemy;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.viewer.game.RoadElementsViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;

import static org.mockito.Mockito.*;

public class RoadElementsViewerTest {
    private GUI gui;
    private Road road;
    private Player player;
    private Enemy enemy;
    private PowerUps powerUp;
    private Shots shot;

    private RoadElementsViewer roadElementsViewer;

    @BeforeEach
    public void setUp() {
        gui = mock(GUI.class);
        road = mock(Road.class);

        // Mock player
        player = mock(Player.class);
        when(player.getPosition()).thenReturn(new Position(5, 10));

        // Mock enemy
        enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(new Position(15, 10));

        // Mock power-up
        powerUp = mock(PowerUps.class);
        when(powerUp.getPosition()).thenReturn(new Position(20, 15));
        when(powerUp.getType()).thenReturn(PowerUpType.HEAL);

        // Mock shot
        shot = mock(Shots.class);
        when(shot.getPosition()).thenReturn(new Position(25, 20));
        when(shot.getType()).thenReturn(ShotType.LASER);

        // Set up Road with mocked elements
        when(road.getPlayer()).thenReturn(player);
        when(road.getEnemies()).thenReturn(Collections.singletonList(enemy));
        when(road.getPowerUps()).thenReturn(Collections.singletonList(powerUp));
        when(road.getShots()).thenReturn(Collections.singletonList(shot));

        roadElementsViewer = new RoadElementsViewer(road);
    }

    @Test
    public void testDrawElements() throws IOException {
        roadElementsViewer.drawElements(gui);

        // Verify player is drawn
        verify(gui).drawPlayer(new Position(5, 10));

        // Verify enemy is drawn
        verify(gui).drawEnemy(new Position(15, 10), enemy);

        // Verify power-up is drawn
        verify(gui).drawPowerUp(new Position(20, 15), powerUp.getType());

        // Verify shot is drawn
        verify(gui).drawShot(new Position(25, 20), shot.getType());
    }
}
