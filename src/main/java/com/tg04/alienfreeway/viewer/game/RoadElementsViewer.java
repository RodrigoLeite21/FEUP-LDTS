package com.tg04.alienfreeway.viewer.game;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.viewer.Viewer;

import java.io.IOException;

public class RoadElementsViewer extends Viewer<Road> {
    private final PlayerViewer playerViewer;
    private final EnemyViewer enemyViewer;
    private final PowerUpsViewer powerUpsViewer;
    private final ShotsViewer shotsViewer;



    public RoadElementsViewer(Road road) {
        super(road);
        this.playerViewer = new PlayerViewer(road.getPlayer());
        this.enemyViewer = new EnemyViewer(road.getEnemies());
        this.powerUpsViewer = new PowerUpsViewer(road.getPowerUps());
        this.shotsViewer = new ShotsViewer(road.getShots());

    }

    @Override
    protected void drawElements(GUI gui) throws IOException {
        playerViewer.draw(gui);
        enemyViewer.draw(gui);
        powerUpsViewer.draw(gui);
        shotsViewer.draw(gui);
    }

    private void drawPlayerStats(GUI gui) {
        Road road = getModel();
        int yOffset = 0;

        // Draw stats at the top-left of the screen
        gui.drawText(new Position(1, yOffset++), "Health: " + road.getPlayer().getHealth(), "#FFFFFF");
        gui.drawText(new Position(1, yOffset++), "Wallet: " + road.getPlayer().getWallet(), "#FFFFFF");

        // Optional: High score can be displayed here if available
        gui.drawText(new Position(1, yOffset), "High Score: " + getHighScore(), "#FFFFFF");
    }


    private int getHighScore() {
        // For now, just return a dummy value
        return 1000;
    }
}

