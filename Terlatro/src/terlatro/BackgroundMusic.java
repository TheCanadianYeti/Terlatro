/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package terlatro;

/**
 *
 * @author Marcus Podnar
 */
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.BufferedInputStream;
import java.io.InputStream;

public class BackgroundMusic {
    private static Clip clip;

    public static void start(String resourcePath) {
        stop();
        try {
            InputStream rawStream = BackgroundMusic.class.getResourceAsStream(resourcePath);
            if (rawStream == null) {
                System.out.println("Could not find resource: " + resourcePath);
                return;
            }

            // BufferedInputStream is required for AudioSystem to read from resources
            BufferedInputStream bufferedStream = new BufferedInputStream(rawStream);
            AudioInputStream stream = AudioSystem.getAudioInputStream(bufferedStream);

            clip = AudioSystem.getClip();
            clip.open(stream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception e) {
            System.out.println("Could not play music: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void stop() {
        if (clip != null) {
            clip.stop();
            clip.close();
            clip = null;
        }
    }
}