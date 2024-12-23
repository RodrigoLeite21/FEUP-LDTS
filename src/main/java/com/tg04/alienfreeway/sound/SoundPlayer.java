package com.tg04.alienfreeway.sound;

import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;

public class SoundPlayer {
    private static Clip backgroundClip;

    public static void playSound(String filePath) {
        try {
            URL soundFile = SoundPlayer.class.getClassLoader().getResource(filePath);
            if (soundFile == null) {
                System.out.println("Sound file not found: " + filePath);
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                }
            });

            clip.start();

            while (clip.isRunning()) {
                Thread.sleep(50);
            }
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException | InterruptedException e) {
            e.printStackTrace();
        }
    }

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
            backgroundClip.loop(Clip.LOOP_CONTINUOUSLY);
            backgroundClip.start();
            System.out.println("Background music started: " + filePath);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public static void stopBackgroundMusic() {
        if (backgroundClip != null && backgroundClip.isRunning()) {
            backgroundClip.stop();
            backgroundClip.close();
            System.out.println("Background music stopped.");
        }
    }
}
