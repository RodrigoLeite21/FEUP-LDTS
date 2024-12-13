package com.map.alienfreeway.controller.game;

public class RoadController extends GameController {
    private final PlayerControlLer playerController;
    private final EnemyController enemyController;
    public RoadController(Road road) {
        super(road);
        this.playerController = new PlayerController(road);
        this.enemyController = new EnemyController(road);
    }

    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (action == GUI.ACTION.QUIT || getModel().getPLayer().getHealth() == 0)
        {
            game.setState(new MenuState(new Menu())); //game over menu -> falta implementar
        } else {
            playerController.step(game, action, time);
            enemyController.step(game, action, time);
        }
    }

}
