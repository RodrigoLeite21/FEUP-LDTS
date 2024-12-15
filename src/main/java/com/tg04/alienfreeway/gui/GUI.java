package com.tg04.alienfreeway.gui;

import com.tg04.alienfreeway.model.Position;
import com.tg04.alienfreeway.model.game.elements.PowerUpType;
import com.tg04.alienfreeway.model.game.elements.ShotType;

import java.io.IOException;

public interface GUI {
    ACTION getNextAction() throws IOException;

    void drawPlayer(Position position);

    void drawWall(Position position);

    void drawEnemy(Position position);

    void drawText(Position position, String text, String color);

    void drawShot(Position position, ShotType shotType);

    void drawPowerUp(Position position, PowerUpType type);

    void clear();

    void refresh() throws IOException;

    void close() throws IOException;

    enum ACTION {UP, RIGHT, DOWN, LEFT, NONE, PAUSE, QUIT, SELECT}
}