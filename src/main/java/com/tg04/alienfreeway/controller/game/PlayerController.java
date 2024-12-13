package com.map.alienfreeway.controller.game;

import com.tg04.alienfreeway.controller.game.GameController;

public class PlayerController extends GameController {
    public PlayerController(Road road) {
        super(road);
    }

    public void movePlayerLeft() {
        movePlayer(getModel().getPLayer().getPosition().getLeft());
    }

    public void movePlayerRight() {
        movePlayer(getModel().getPLayer().getPosition().getRight());
    }

    public void movePlayerUp() {
        movePlayer(getModel().getPLayer().getPosition().getUp());
    }

    public void movePlayerDown() {
        movePlayer(getModel().getPLayer().getPosition().getDown());
    }

    private void movePlayer(Position position) {
        if (getModel().isEmpty(position)) {
            getModel().getPlayer().setPosition(position);
            if (getModel().isEnemy(position)) getModel().getPlayer().decreaseHealth();
        }
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        switch (action) {
            case GUI.ACTION.LEFT: {
                movePlayerLeft();
                break;
            }
            case GUI.ACTION.RIGHT: {
                movePlayerRight();
                break;
            }
            case GUI.ACTION.UP: {
                movePlayerUp();
                break;
            }
            case GUI.ACTION.DOWN: {
                movePlayerDown();
                break;
            }
        }
    }
}