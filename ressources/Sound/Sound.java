package ressources.Sound;
import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;


public class Sound {
    String filepath;
    Sound next;

    public Sound(String filePath){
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
            File audioFile = new File(filepath);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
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
}