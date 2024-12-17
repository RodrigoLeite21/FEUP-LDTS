package com.tg04.alienfreeway.sound;

import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;

public class SoundPlayer {
    private static Clip backgroundClip;

    // Plays a short sound effect
    public static void playSound(String filePath) {
        try {
            URL soundFile = SoundPlayer.class.getClassLoader().getResource(filePath);
            if (soundFile == null) {
                System.out.println("Sound file not found: " + filePath);
                return;
            }

            // Open audio stream and clip
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            // Listener to close the clip when the sound finishes
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                }
            });

            clip.start();

            // Keep thread active while the sound plays
            while (clip.isRunning()) {
                Thread.sleep(50);
            }
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Plays looping background music
    public static void playBackgroundMusic(String filePath) {
        try {
            URL musicFile = SoundPlayer.class.getClassLoader().getResource(filePath);
            if (musicFile == null) {
                System.out.println("Background music file not found: " + filePath);
                return;
            }

            // Open audio stream and loop clip
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(musicFile);
            backgroundClip = AudioSystem.getClip();
            backgroundClip.open(audioStream);
            backgroundClip.loop(Clip.LOOP_CONTINUOUSLY); // Loop forever
            backgroundClip.start();
            System.out.println("Background music started: " + filePath);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    // Stops the background music
    public static void stopBackgroundMusic() {
        if (backgroundClip != null && backgroundClip.isRunning()) {
            backgroundClip.stop();
            backgroundClip.close();
            System.out.println("Background music stopped.");
        }
    }
}
