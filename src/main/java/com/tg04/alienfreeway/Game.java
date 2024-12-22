package com.tg04.alienfreeway;

import com.tg04.alienfreeway.gui.LanternaGUI;
import com.tg04.alienfreeway.sound.SoundPlayer;
import com.tg04.alienfreeway.states.MainMenuState;
import com.tg04.alienfreeway.states.State;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Game {
    private final LanternaGUI gui;
    private State state;
    private State previousState;

    // Default constructor
    public Game() throws IOException, FontFormatException, URISyntaxException {
        this(new LanternaGUI(80, 24));
    }

    // Constructor with GUI injection
    public Game(LanternaGUI gui) {
        this.gui = gui;
        this.state = new MainMenuState();
        System.out.println("Game initialized with MainMenuState");
    }

    public static void main(String[] args) throws IOException, FontFormatException, URISyntaxException {
        new Game().start();
    }

    public void setState(State state) {
        setState(state, true); // Default behavior saves previous state
    }

    public void setState(State state, boolean savePrevious) {
        if (savePrevious && this.state != null) {
            this.previousState = this.state; // Save the previous state only if required
        }
        this.state = state;
    }

    public State getState() {
        return this.state;
    }

    public State getPreviousState() {
        return this.previousState;
    }


    public void start() throws IOException {
        int FPS = 50;
        int frameTime = 1000 / FPS;

        try {
            // Start background music
            SoundPlayer.playBackgroundMusic("sounds/background.wav");

            while (this.state != null) {
                long startTime = System.currentTimeMillis();

                state.step(this, gui, startTime);

                long elapsedTime = System.currentTimeMillis() - startTime;
                long sleepTime = frameTime - elapsedTime;

                if (sleepTime > 0) {
                    Thread.sleep(sleepTime);
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            // Stop background music and close GUI when the game exits
            SoundPlayer.stopBackgroundMusic();
            gui.close();
        }
    }


}
