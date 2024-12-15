package com.tg04.alienfreeway.viewer.game;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.elements.PowerUps;
import com.tg04.alienfreeway.model.game.elements.Shots;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.viewer.Viewer;

import java.io.IOException;
import java.util.List;

class RoadViewer extends Viewer<Road> {
    private final PlayerViewer playerViewer;
    private final EnemyViewer enemyViewer;
    private final ShotsViewer shotsViewer;
    private final PowerUpsViewer powerUpsViewer;
    private final BackgroundViewer backgroundViewer;

    public RoadViewer(Road road, Player player, List<Enemy> enemies, List<Shots> shots, List<PowerUps> powerUps) {
        super(road);
        this.playerViewer = new PlayerViewer(player);
        this.enemyViewer = new EnemyViewer(enemies);
        this.shotsViewer = new ShotsViewer(shots);
        this.powerUpsViewer = new PowerUpsViewer(powerUps);
        this.backgroundViewer = new BackgroundViewer(road);
    }

    @Override
    protected void drawElements(GUI gui) throws IOException {
        backgroundViewer.draw(gui);
        playerViewer.draw(gui);
        enemyViewer.draw(gui);
        shotsViewer.draw(gui);
        powerUpsViewer.draw(gui);
    }
}
