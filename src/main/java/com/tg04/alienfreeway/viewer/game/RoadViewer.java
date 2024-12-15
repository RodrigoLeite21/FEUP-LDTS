package com.tg04.alienfreeway.viewer.game;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.viewer.Viewer;

import java.io.IOException;

public class RoadViewer extends Viewer<Road> {
    private final PlayerViewer playerViewer;
    private final EnemyViewer enemyViewer;
    private final PowerUpsViewer powerUpsViewer;
    private final ShotsViewer shotsViewer;
    private final WallViewer wallViewer;
    private final BackgroundViewer backgroundViewer;

    public RoadViewer(Road road) {
        super(road);
        this.playerViewer = new PlayerViewer(road.getPlayer());
        this.enemyViewer = new EnemyViewer(road.getEnemies());
        this.powerUpsViewer = new PowerUpsViewer(road.getPowerUps());
        this.shotsViewer = new ShotsViewer(road.getShots());
        this.wallViewer = new WallViewer(road);
        this.backgroundViewer = new BackgroundViewer(road);
    }

    @Override
    protected void drawElements(GUI gui) throws IOException {
        wallViewer.draw(gui);      // Draw walls (background)
        powerUpsViewer.draw(gui); // Draw power-ups
        enemyViewer.draw(gui);    // Draw enemies
        shotsViewer.draw(gui);    // Draw shots
        playerViewer.draw(gui);   // Draw player
        backgroundViewer.draw(gui);
    }
}

