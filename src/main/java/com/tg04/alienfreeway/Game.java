package com.tg04.alienfreeway;



import com.tg04.alienfreeway.gui.LanternaGUI;
import com.tg04.alienfreeway.states.GameState;
import com.tg04.alienfreeway.states.MainMenuState;
import com.tg04.alienfreeway.states.State;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Game {
    private final LanternaGUI gui;
    private State state;
    private State previousState;


    public Game() throws IOException, FontFormatException, URISyntaxException {
        this.gui = new LanternaGUI(80, 24);
        this.state = new MainMenuState();

    }


    public static void main(String[] args) throws IOException, FontFormatException, URISyntaxException {
        new Game().start();

    }


    public void setState(State state) {
        if(state instanceof GameState){
            previousState = state;
        }

        this.state = state;
    }

    public State getCurrentState() {
        return this.state;
    }

    public State getPreviousState() {
        return this.previousState;
    }


    private void start() throws IOException {
        int FPS = 10;
        int frameTime = 1000 / FPS;

        while (this.state != null) {
            long startTime = System.currentTimeMillis();

            state.step(this, gui, startTime);

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;

            try {
                if (sleepTime > 0) {
                    Thread.sleep(sleepTime);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            gui.close();
        }
    }



}