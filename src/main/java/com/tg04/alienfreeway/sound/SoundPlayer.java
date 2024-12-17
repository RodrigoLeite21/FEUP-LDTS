package com.tg04.alienfreeway.sound;

import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;

public class SoundPlayer {
    public static void playSound(String filePath) {
        try {
            URL soundFile = SoundPlayer.class.getClassLoader().getResource(filePath);
            if (soundFile == null) {
                System.out.println("Sound file not found: " + filePath);
                return;
            }

            // Abrir o fluxo de áudio e criar o Clip
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            // Adicionar um Listener para garantir que o som toca até o fim
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                }
            });

            clip.start();

            // Manter a thread ativa enquanto o som estiver tocando
            while (clip.isRunning()) {
                Thread.sleep(50);
            }
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}

