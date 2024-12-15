// Updated RoadController with PowerUp Integration and Movement
package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.Player;
import com.tg04.alienfreeway.model.game.elements.Shots;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.states.GameOverState;
import com.tg04.alienfreeway.states.MidGameMenuState;
import com.tg04.alienfreeway.viewer.game.BackgroundViewer;
import com.tg04.alienfreeway.viewer.game.RoadElementsViewer;
import com.tg04.alienfreeway.viewer.game.RoadViewer;


import java.io.IOException;
import java.util.Iterator;


public class RoadController extends GameController {
    private final PlayerController playerController;
    private final EnemyController enemyController;
    private final PowerUpsController powerUpsController;
    private final ShotsController shotsController;

    private final RoadViewer roadViewer;
    private final RoadElementsViewer roadElementsViewer;

    public RoadController(Road road) {
        super(road);
        System.out.println("RoadController initialized");
        this.powerUpsController = new PowerUpsController(road);
        this.playerController = new PlayerController(road);
        this.enemyController = new EnemyController(road);
        this.shotsController = new ShotsController(road);

        this.roadElementsViewer = new RoadElementsViewer(road);
        this.roadViewer = new RoadViewer(road);
    }



    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        Player player = getModel().getPlayer();
        if (action == GUI.ACTION.QUIT || player.getHealth() <= 0) {
            game.setState(new GameOverState(player));
            return;
        } else if (action == GUI.ACTION.PAUSE) {
            game.setState(new MidGameMenuState(player));
            return;
        } else {

            playerController.step(game, action, time);
            enemyController.step(game, action, time);
            powerUpsController.step(game, action, time);
            shotsController.step(game, action, time); // Move shots and check collisions

        }
    }

    @Override
    public void render(GUI gui) throws IOException {
        gui.clear(); // Limpa a tela apenas UMA vez

        // Renderize o fundo primeiro
        roadViewer.draw(gui);

        // Renderize os elementos do jogo
        roadElementsViewer.draw(gui);

        // Atualize a tela apenas UMA vez no final
        gui.refresh();
    }

}
