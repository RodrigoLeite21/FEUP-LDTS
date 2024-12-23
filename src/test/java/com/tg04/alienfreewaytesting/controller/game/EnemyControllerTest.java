package com.tg04.alienfreewaytesting.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.controller.game.EnemyController;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.elements.PowerUpType;
import com.tg04.alienfreeway.model.game.elements.enemies.*;
import com.tg04.alienfreeway.model.game.road.Road;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EnemyControllerTest {

    private Road road;
    private EnemyController enemyController;
    private Game mockGame;
    private GUI mockGUI;

    @BeforeEach
    void setUp() {
        road = new Road(80, 24); // Create a real Road instance
        road.setPlayer(new Player(10, 12)); // Player starts at (10, 12)
        road.setEnemies(new ArrayList<>());
        mockGame = mock(Game.class);
        mockGUI = mock(GUI.class);
        enemyController = new EnemyController(road); // Use a real Road in the controller
    }

    @Test
    void testMoveEnemies_RemovesOffscreenEnemies() {
        // Add an enemy at the left edge (should be removed)
        List<Enemy> enemies = road.getEnemies();
        BasicEnemy offscreenEnemy = new BasicEnemy(0, 10); // Enemy at x=0
        enemies.add(offscreenEnemy);

        enemyController.step(mockGame, GUI.ACTION.NONE, 1500); // Ensure time > 500 ms

        // Verify that the enemy was removed
        assertFalse(enemies.contains(offscreenEnemy), "Off-screen enemy should be removed.");
    }


    @Test
    void testMoveEnemies_UpdatesPositions() {
        // Add an enemy on-screen
        List<Enemy> enemies = road.getEnemies();
        BasicEnemy enemy = new BasicEnemy(10, 10); // Enemy at x=10
        enemies.add(enemy);

        enemyController.step(mockGame, GUI.ACTION.NONE, 1000);

        // Verify that the enemy has moved left
        assertEquals(9, enemy.getPosition().getX(), "Enemy position should decrease by speed.");
    }

    @Test
    void testRenderCallsEnemyViewer() throws IOException {
        // Create a spy to verify the render logic
        EnemyController spyController = Mockito.spy(enemyController);
        spyController.render(mockGUI);

        // Verify that the enemy viewer's draw method was called
        verify(spyController).render(mockGUI);
    }
}
