package com.tg04.alienfreewaytesting.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.elements.PowerUpType;
import com.tg04.alienfreeway.model.game.elements.PowerUps;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.controller.game.PowerUpsController;
import com.tg04.alienfreeway.viewer.game.PowerUpsViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PowerUpsControllerTest {
    private Road mockRoad;
    private Game mockGame;
    private Player mockPlayer;
    private GUI mockGUI;
    private PowerUpsController powerUpsController;

    @BeforeEach
    void setUp() {
        mockRoad = mock(Road.class);
        mockGame = mock(Game.class);
        mockPlayer = mock(Player.class);
        mockGUI = mock(GUI.class);

        when(mockRoad.getPlayer()).thenReturn(mockPlayer);
        when(mockRoad.getPowerUps()).thenReturn(new ArrayList<>());
        when(mockRoad.getEnemies()).thenReturn(new ArrayList<>());
        when(mockRoad.getWidth()).thenReturn(10);
        when(mockRoad.getHeight()).thenReturn(5);

        powerUpsController = new PowerUpsController(mockRoad);
    }

    @Test
    void testSpawnPowerUps() {
        when(mockPlayer.getPosition()).thenReturn(new Position(0, 0)); // Avoid NPE

        long initialTime = 0;
        long spawnTime = initialTime + 10000; // 10 seconds later

        powerUpsController.step(mockGame, GUI.ACTION.NONE, spawnTime);

        List<PowerUps> powerUps = mockRoad.getPowerUps();
        assertEquals(1, powerUps.size(), "One power-up should be spawned after 10 seconds.");
        PowerUps spawnedPowerUp = powerUps.get(0);

        assertNotNull(spawnedPowerUp, "The spawned power-up should not be null.");
        assertTrue(spawnedPowerUp.getPosition().getX() >= 0, "Power-up should spawn within the screen bounds.");
        assertTrue(spawnedPowerUp.getPosition().getY() >= 1 && spawnedPowerUp.getPosition().getY() < 5, "Power-up Y position should be within screen bounds.");
    }

    // Mock-based test: Power-up collision
    @Test
    void testPowerUpCollision() {
        List<PowerUps> powerUps = new ArrayList<>();
        PowerUps mockPowerUp = mock(PowerUps.class);
        when(mockPowerUp.getPosition()).thenReturn(new Position(2, 2));
        when(mockPowerUp.getType()).thenReturn(PowerUpType.DOUBLE_MONEY);
        powerUps.add(mockPowerUp);

        when(mockPlayer.getPosition()).thenReturn(new Position(2, 2)); // Player collides with power-up
        when(mockRoad.getPowerUps()).thenReturn(powerUps);

        powerUpsController.step(mockGame, GUI.ACTION.NONE, 500);

        assertTrue(powerUps.isEmpty(), "Power-up should be removed after collision.");
        verify(mockPlayer, times(1)).activatePowerUp(PowerUpType.DOUBLE_MONEY, 200);
    }

    @Test
    void testSlowDownEnemiesPowerUp() {
        // Avoid NPE
        when(mockPlayer.getPosition()).thenReturn(new Position(0, 0));

        // Create mock enemies with initial speeds
        List<Enemy> enemies = new ArrayList<>();
        Enemy mockEnemy1 = mock(Enemy.class);
        Enemy mockEnemy2 = mock(Enemy.class);
        when(mockEnemy1.getSpeed()).thenReturn(3);
        when(mockEnemy2.getSpeed()).thenReturn(2);

        // Add mock enemies to the road
        enemies.add(mockEnemy1);
        enemies.add(mockEnemy2);
        when(mockRoad.getEnemies()).thenReturn(enemies);

        // Simulate a SLOW_ENEMIES power-up in the model
        List<PowerUps> powerUps = new ArrayList<>();
        PowerUps mockPowerUp = mock(PowerUps.class);
        when(mockPowerUp.getPosition()).thenReturn(new Position(2, 2));
        when(mockPowerUp.getType()).thenReturn(PowerUpType.SLOW_ENEMIES);
        powerUps.add(mockPowerUp);
        when(mockRoad.getPowerUps()).thenReturn(powerUps);

        // Simulate the player collecting the power-up
        when(mockPlayer.getPosition()).thenReturn(new Position(2, 2)); // Collision with power-up

        // Act: Trigger the game loop to process the power-up
        powerUpsController.step(mockGame, GUI.ACTION.NONE, 10000); // Spawn time
        powerUpsController.step(mockGame, GUI.ACTION.NONE, 20000); // Slow effect applied

        // Assert: Verify that the enemies' speeds are reduced
        verify(mockEnemy1, times(1)).setSpeed(2); // Speed reduced by 1
        verify(mockEnemy2, times(1)).setSpeed(1); // Speed reduced by 1
    }



    @Test
    void testPowerUpMovement() {
        when(mockPlayer.getPosition()).thenReturn(new Position(0, 0)); // Avoid NPE

        List<PowerUps> powerUps = new ArrayList<>();
        PowerUps mockPowerUp = mock(PowerUps.class);
        when(mockPowerUp.getPosition()).thenReturn(new Position(5, 2));
        powerUps.add(mockPowerUp);

        when(mockRoad.getPowerUps()).thenReturn(powerUps);

        powerUpsController.step(mockGame, GUI.ACTION.NONE, 500);

        verify(mockPowerUp, times(1)).setPosition(new Position(4, 2));
    }

    @Test
    void testRenderPowerUps() throws IOException {
        // Arrange
        List<PowerUps> powerUps = new ArrayList<>();
        PowerUps powerUp1 = new PowerUps(new Position(5, 5), PowerUpType.DOUBLE_SHOT_SPEED, 200);
        PowerUps powerUp2 = new PowerUps(new Position(3, 3), PowerUpType.HEAL, 200);
        powerUps.add(powerUp1);
        powerUps.add(powerUp2);

        when(mockRoad.getPowerUps()).thenReturn(powerUps);

        // Spy on PowerUpsViewer
        PowerUpsViewer spyViewer = spy(new PowerUpsViewer(powerUps));
        PowerUpsController controllerWithSpy = new PowerUpsController(mockRoad) {
            @Override
            public void render(GUI gui) throws IOException {
                spyViewer.draw(gui);
            }
        };

        // Act
        controllerWithSpy.render(mockGUI);

        // Assert
        verify(mockGUI, times(1)).drawPowerUp(new Position(5, 5), PowerUpType.DOUBLE_SHOT_SPEED);
        verify(mockGUI, times(1)).drawPowerUp(new Position(3, 3), PowerUpType.HEAL);
    }
}
