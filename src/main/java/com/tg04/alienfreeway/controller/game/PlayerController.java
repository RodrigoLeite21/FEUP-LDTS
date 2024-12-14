package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.controller.game.GameController;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.model.game.elements.Player;

public class PlayerController extends GameController {
    public PlayerController(Road road) {
        super(road);
    }

    public void movePlayerLeft() {
        Player player = (Player) getModel().getPlayer();
        movePlayer(player.getPosition().getLeft());
    }

    public void movePlayerRight() {
        Player player = (Player) getModel().getPlayer();
        movePlayer(player.getPosition().getRight());
    }

    public void movePlayerUp() {
        Player player = (Player) getModel().getPlayer();
        movePlayer(player.getPosition().getUp());
    }

    public void movePlayerDown() {
        Player player = (Player) getModel().getPlayer();
        movePlayer(player.getPosition().getDown());
    }

    private void movePlayer(Position position) {
        if (getModel().isEmpty(position)) {
            getModel().getPlayer().setPosition(position);
            if (getModel().isEnemy(position)){
                Player player = (Player) getModel().getPlayer(); // Cast to Player
                player.decreaseHealth();
            }
        }
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        switch (action) {
            case LEFT: {
                movePlayerLeft();
                break;
            }
            case RIGHT: {
                movePlayerRight();
                break;
            }
            case UP: {
                movePlayerUp();
                break;
            }
            case DOWN: {
                movePlayerDown();
                break;
            }
        }
    }
}