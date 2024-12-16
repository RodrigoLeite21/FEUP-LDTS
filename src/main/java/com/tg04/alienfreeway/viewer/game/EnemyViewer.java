package com.tg04.alienfreeway.viewer.game;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.viewer.Viewer;

import java.util.List;

public class EnemyViewer extends Viewer<List<Enemy>> {
    public EnemyViewer(List<Enemy> enemies) {
        super(enemies);
    }



    @Override
    protected void drawElements(GUI gui) {
        for (Enemy enemy : getModel()) {
            if (enemy.getPosition().getY() > 1) {
                gui.drawEnemy(enemy.getPosition(), enemy);
            }
        }
    }
}

