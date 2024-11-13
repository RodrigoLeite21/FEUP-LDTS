package com.map.alienfreeway;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;


import java.io.IOException;

public class Game {
    private Screen screen;

    public Game() throws IOException {
        TerminalSize terminalSize = new TerminalSize(80, 20);
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory().setInitialTerminalSize(terminalSize);
        Terminal terminal = terminalFactory.createTerminal();
        screen = new TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();

    }


    private void draw() throws IOException {

        TextGraphics graphics = screen.newTextGraphics();
        graphics.setBackgroundColor(TextColor.Factory.fromString("#808080")); //set color
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(80, 20), ' ');

        screen.clear();
        screen.refresh();
    }


    private void processKey(KeyStroke key) throws IOException {
        if (key.getKeyType() == KeyType.Escape) {
            //if method in Arena class returns true >> exit
            screen.close();
            System.exit(0);
        }
    }


    public void run() throws IOException {
        while (true) {
            draw();
            KeyStroke key = screen.readInput();
            processKey(key);

        }
    }


}