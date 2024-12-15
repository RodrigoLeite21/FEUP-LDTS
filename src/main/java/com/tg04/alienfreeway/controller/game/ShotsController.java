// ShotsController to manage active shots in the game
package com.tg04.alienfreeway.controller.game;

import com.tg04.alienfreeway.Game;
import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.Shots;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.viewer.game.ShotsViewer;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

public class ShotsController extends GameController {
    private final List<Shots> activeShots;
    private ShotsViewer shotsViewer;

    public ShotsController(Road road) {
        super(road);
        this.activeShots = road.getShots();
        this.shotsViewer = new ShotsViewer(activeShots);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        moveShots();
        checkCollisions();
    }

    @Override
    public void render(GUI gui) throws IOException {
        shotsViewer.draw(gui);
    }

    // Move shots according to their speed and remove off-screen shots
    private void moveShots() {
        Iterator<Shots> iterator = activeShots.iterator();
        while (iterator.hasNext()) {
            Shots shot = iterator.next();
            Position newPosition = new Position(
                    shot.getPosition().getX() + shot.getSpeed(), // Move right based on shot's speed
                    shot.getPosition().getY()
            );

            // Remove the shot if it goes off-screen
            if (newPosition.getX() >= getModel().getWidth()) {
                iterator.remove();
            } else {
                shot.setPosition(newPosition);
            }
        }
    }

    // Check for collisions between shots and enemies
    private void checkCollisions() {
        Iterator<Shots> shotIterator = activeShots.iterator();
        List<Enemy> enemies = getModel().getEnemies();

        while (shotIterator.hasNext()) {
            Shots shot = shotIterator.next();
            boolean hit = false;

            for (Iterator<Enemy> enemyIterator = enemies.iterator(); enemyIterator.hasNext(); ) {
                Enemy enemy = enemyIterator.next();
                if (shot.getPosition().equals(enemy.getPosition())) {
                    enemy.decreaseEnemyHealth(shot.getDamage());
                    hit = true;

                    // Remove enemy if health <= 0
                    if (enemy.getEnemyHealth() <= 0) {
                        enemyIterator.remove();
                    }
                    break; // Stop checking other enemies
                }
            }

            // Remove the shot if it hit an enemy
            if (hit) {
                shotIterator.remove();
            }
        }
    }
}
