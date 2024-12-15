package com.tg04.alienfreeway.viewer.game;

import com.tg04.alienfreeway.gui.GUI;
import com.tg04.alienfreeway.model.game.elements.Wall;
import com.tg04.alienfreeway.model.game.road.Road;
import com.tg04.alienfreeway.viewer.Viewer;

import java.util.List;

public class WallViewer extends Viewer<Road> {
    public WallViewer(Road road) {
        super(road);
    }

    @Override
    protected void drawElements(GUI gui) {
        for (Wall wall : getModel().getWalls()) { // Likely where the error occurs
            gui.drawWall(wall.getPosition());
        }
    }
}

