package com.tg04.alienfreeway.gui;

import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.Enemy;
import com.tg04.alienfreeway.model.game.elements.PowerUpType;
import com.tg04.alienfreeway.model.game.elements.ShotType;
import com.tg04.alienfreeway.model.game.elements.Wall;

import java.io.IOException;
import java.util.List;

public interface GUI {
    ACTION getNextAction() throws IOException;

    void drawPlayer(Position position);

    void drawEnemy(Position position, Enemy enemy);


    void drawText(Position position, String text, String color);

    void drawShot(Position position, ShotType shotType);

    void drawPowerUp(Position position, PowerUpType type);

    void clear();

    void refresh() throws IOException;

    void close() throws IOException;

    void drawBackground(int width, int height);

    enum ACTION {UP, RIGHT, DOWN, LEFT, NONE, PAUSE, QUIT, SELECT}
}