package com.map.alienfreeway.controller.game;

import com.map.alienfreeway.Enemy;

public class EnemyController extends GameController {
    private long lastMovement;

    public EnemyController(Road road) {
        super(road);

        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 1000) {
            for (Enemy enemy : getModel().getEnemies()) {
                moveEnemy(enemy, enemy.getPosition().getRandomNeighbour());
            }
            this.lastMovement = time;
        }
    }

    private void moveEnemy(Enemy enemy, Position position) {
        if (getModel().isEmpty(position)) {
            enemy.setPosition(position);
        }
        if (getModel().getPLayer().getPosition().equals(position)) {
            getModel().getPLayer().decreaseHealth();
    }
}}
