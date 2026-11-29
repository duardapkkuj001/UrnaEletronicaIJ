package urna;

import java.awt.Toolkit;
import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;

/**
 * Toca os sons da urna (arquivos .wav dentro do pacote urna.sons).
 */
public class Sons {

    public static void tocar(String nome) {
        try {
            URL url = Sons.class.getResource("/urna/sons/" + nome + ".wav");
            if (url == null) {
                Toolkit.getDefaultToolkit().beep();
                return;
            }
            AudioInputStream audio = AudioSystem.getAudioInputStream(url);
            Clip clip = AudioSystem.getClip();
            // Libera o recurso de áudio quando o som termina
            clip.addLineListener(ev -> {
                if (ev.getType() == LineEvent.Type.STOP) {
                    clip.close();
                }
            });
            clip.open(audio);
            audio.close();
            clip.start(); // toca sem travar a tela
        } catch (Exception ex) {
            Toolkit.getDefaultToolkit().beep();
        }
    }
}
