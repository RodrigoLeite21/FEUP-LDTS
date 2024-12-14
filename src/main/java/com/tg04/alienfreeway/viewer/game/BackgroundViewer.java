package com.tg04.alienfreeway.viewer.game;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.viewer.Viewer;

class BackgroundViewer extends Viewer<Road> {
    public BackgroundViewer(Road road) {
        super(road);
    }

    @Override
    protected void drawElements(GUI gui) {
        Road road = getModel();

        // Draw top wall
        for (int x = 0; x < road.getWidth(); x++) {
            gui.drawWall(new Position(x, 0));
        }

        // Draw bottom wall
        for (int x = 0; x < road.getWidth(); x++) {
            gui.drawWall(new Position(x, road.getHeight() - 1));
        }

        // Draw road lanes and slashes
        for (int y = 1; y < road.getHeight() - 1; y++) {
            if (y == 1 || y == road.getHeight() - 2) {
                for (int x = 0; x < road.getWidth(); x += 2) {
                    gui.drawText(new Position(x, y), "/", "#FFFFFF");
                }
            } else if (y % 4 == 0) {
                for (int x = 5; x < road.getWidth() - 5; x += 6) {
                    gui.drawText(new Position(x, y), "-", "#FFFFFF");
                }
            }
        }
    }
}
