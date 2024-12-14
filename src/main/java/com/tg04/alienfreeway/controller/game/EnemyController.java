package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Element;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.road.Road;

import java.io.IOException;

public class EnemyController extends GameController {
    private long lastMovement;

    public EnemyController(Road road) {
        super(road);
        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 500) {
            for (Element enemy : getModel().getEnemies())
                moveEnemy(enemy, enemy.getPosition().getRandomNeighbour());
            this.lastMovement = time;
        }
    }

    private void moveEnemy(Element enemy, Position position) {
        if (getModel().isEmpty(position)) {
            enemy.setPosition(position);
            if (getModel().getPlayer().getPosition().equals(position)) {
                Player player = (Player) getModel().getPlayer();
                player.decreaseHealth();
            }
        }
    }
}