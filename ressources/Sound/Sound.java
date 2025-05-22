package ressources.Sound;

import java.io.File;
import javax.sound.sampled.*;

public class Sound {
    private String filepath;
    private Sound next;
    private Clip clip;
    private boolean isPlaying = false;

    public Sound(String filePath) {
        this.filepath = filePath;
    }

    public Sound getNext() {
        return next;
    }

    public void setNext(Sound next) {
        this.next = next;
    }

    public void play() {
        try {
            if (clip != null && clip.isRunning()) {
                clip.stop();
                clip.close();
            }
            File audioFile = new File(filepath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            clip = AudioSystem.getClip();
            clip.open(audioStream);
            isPlaying = true;

            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                    isPlaying = false;
                    if (next != null) {
                        next.play();
                    }
                }
            });

            clip.start();
        } catch (Exception e) {
            System.out.println("Erreur lors de la lecture du fichier audio : " + e.getMessage());
        }
    }

    public void stop() {
        if (clip != null && clip.isRunning()) {
            clip.stop();
            clip.close();
            isPlaying = false;
        }
    }

    public boolean isIsPlaying() {
        return isPlaying;
    }

    /**
     * Ajuste le volume du clip.
     * @param volume Valeur entre 0.0 (muet) et 1.0 (volume max)
     */
    public void setVolume(float volume) {
        if (clip != null && clip.isOpen()) {
            try {
                FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                float min = gainControl.getMinimum(); // typiquement autour de -80 dB
                float max = gainControl.getMaximum(); // typiquement 6 dB
                float dB = min + (max - min) * volume;
                gainControl.setValue(dB);
            } catch (Exception e) {
                System.out.println("Volume non supporté : " + e.getMessage());
            }
        }
    }
}
