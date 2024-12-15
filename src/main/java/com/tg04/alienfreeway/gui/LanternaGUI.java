package com.tg04.alienfreeway.gui;

import com.tg04.alienfreeway.model.Position;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;
import com.tg04.alienfreeway.model.game.elements.PowerUpType;
import com.tg04.alienfreeway.model.game.elements.ShotType;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;

public class LanternaGUI implements GUI {
    private final Screen screen;

    public LanternaGUI(Screen screen) {
        this.screen = screen;
    }

    public LanternaGUI(int width, int height) throws IOException, FontFormatException, URISyntaxException {
        AWTTerminalFontConfiguration fontConfig = loadSquareFont();
        Terminal terminal = createTerminal(width, height, fontConfig);
        this.screen = createScreen(terminal);
    }

    private Screen createScreen(Terminal terminal) throws IOException {
        final Screen screen;
        screen = new TerminalScreen(terminal);

        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
        return screen;
    }

    private Terminal createTerminal(int width, int height, AWTTerminalFontConfiguration fontConfig) throws IOException {
        TerminalSize terminalSize = new TerminalSize(width, height + 1);
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory()
                .setInitialTerminalSize(terminalSize);
        terminalFactory.setForceAWTOverSwing(true);
        terminalFactory.setTerminalEmulatorFontConfiguration(fontConfig);
        Terminal terminal = terminalFactory.createTerminal();
        return terminal;
    }

    private AWTTerminalFontConfiguration loadSquareFont() throws URISyntaxException, FontFormatException, IOException {
        URL resource = getClass().getClassLoader().getResource("fonts/square.ttf");
        File fontFile = new File(resource.toURI());
        Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        ge.registerFont(font);

        Font loadedFont = font.deriveFont(Font.PLAIN, 25);
        AWTTerminalFontConfiguration fontConfig = AWTTerminalFontConfiguration.newInstance(loadedFont);
        return fontConfig;
    }

    public ACTION getNextAction() throws IOException {
        KeyStroke keyStroke = screen.pollInput();
        if (keyStroke == null) return ACTION.NONE;

        if (keyStroke.getKeyType() == KeyType.EOF) return ACTION.QUIT;
        if (keyStroke.getKeyType() == KeyType.Character && keyStroke.getCharacter() == 'q') return ACTION.QUIT;

        if (keyStroke.getKeyType() == KeyType.ArrowUp) return ACTION.UP;
        if (keyStroke.getKeyType() == KeyType.ArrowRight) return ACTION.RIGHT;
        if (keyStroke.getKeyType() == KeyType.ArrowDown) return ACTION.DOWN;
        if (keyStroke.getKeyType() == KeyType.ArrowLeft) return ACTION.LEFT;

        if (keyStroke.getKeyType() == KeyType.Enter) return ACTION.SELECT;

        if(keyStroke.getKeyType() == KeyType.Escape) return ACTION.PAUSE;

        return ACTION.NONE;
    }

    @Override
    public void drawPlayer(Position position) {
        drawCharacter(position.getX(), position.getY(), 'P', "#FFD700");
    }

    @Override
    public void drawWall(Position position) {
        drawCharacter(position.getX(), position.getY(), '#', "#3333FF");
    }

    @Override
    public void drawEnemy(Position position) {
        drawCharacter(position.getX(), position.getY(), '@', "#CC0000");
    }

    @Override
    public void drawText(Position position, String text, String color) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.Factory.fromString(color));
        tg.putString(position.getX(), position.getY(), text);
    }

    private void drawCharacter(int x, int y, char c, String color) {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.Factory.fromString(color));
        tg.putString(x, y + 1, "" + c);
    }

    @Override
    public void drawShot(Position position, ShotType shotType) {
        String color;
        switch (shotType) {
            case BULLET:
                color = "#FFD700"; // Gold for bullets
                break;
            case MISSILE:
                color = "#FF4500"; // Orange for missiles
                break;
            case LASER:
                color = "#00FFFF"; // Cyan for lasers
                break;
            case POWER_SHOT:
                color = "#FF0000"; // Red for power shots
                break;
            default:
                color = "#FFFFFF"; // Default white
        }
        drawCharacter(position.getX(), position.getY(), '*', color);
    }

    @Override
    public void drawPowerUp(Position position, PowerUpType type) {
        String color;
        char symbol;

        switch (type) {
            case DOUBLE_SHOT_SPEED:
                color = "#00FFFF"; // Cyan for Double Shot Speed
                symbol = 'S';      // 'S' for Speed
                break;
            case TEMPORARY_IMMUNITY:
                color = "#FFD700"; // Gold for Temporary Immunity
                symbol = 'I';      // 'I' for Immunity
                break;
            case DOUBLE_MONEY:
                color = "#00FF00"; // Green for Double Money
                symbol = '$';      // '$' for Money
                break;
            default:
                color = "#FFFFFF"; // White as fallback
                symbol = '?';
        }

        drawCharacter(position.getX(), position.getY(), symbol, color);
    }


    public void drawBackground(int width, int height) {
        for (int x = 0; x < width; x++) {
            drawCharacter(x, 0, '#', "#FFFFFF"); // Top wall
            drawCharacter(x, height - 1, '#', "#FFFFFF"); // Bottom wall
        }

        for (int y = 1; y < height - 1; y++) {
            if (y == 1 || y == height - 2) {
                for (int x = 0; x < width; x += 2) {
                    drawCharacter(x, y, '/', "#FFFFFF"); // Diagonal slashes
                }
            } else if (y % 4 == 0) {
                for (int x = 5; x < width - 5; x += 6) {
                    drawCharacter(x, y, '-', "#FFFFFF"); // Lane dividers
                }
            }
        }
    }




    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() throws IOException {
        screen.refresh();
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }
}
