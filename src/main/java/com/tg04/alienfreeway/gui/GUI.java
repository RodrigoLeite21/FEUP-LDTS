package com.tg04.alienfreeway.gui;

import com.tg04.alienfreeway.model.Position;

import java.io.IOException;

public interface GUI {
    ACTION getNextAction() throws IOException;

    void drawPlayer(Position position);

    void drawWall(Position position);

    void drawEnemy(Position position);

    void drawPowerUp(Position position);

    void drawShot(Position position);

    void drawText(Position position, String text, String color);

    void clear();

    void refresh() throws IOException;

    void close() throws IOException;

    enum ACTION {UP, RIGHT, DOWN, LEFT, NONE, QUIT, SELECT}
}