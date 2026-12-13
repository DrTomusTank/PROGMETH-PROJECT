/* Little Sprout Farm: plays sound effects and background music. */
package gui.util;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.net.URL;

/** Plays sound effects and background music. */
public final class SoundManager {
    private static final double MUSIC_VOLUME = 0.25;
    private static MediaPlayer music;    // เครื่องเล่นเพลง
    private static String musicKey;      // ชื่อเพลงที่เล่นอยู่

    private SoundManager() {
    }

    private static URL find(String key) {
        return SoundManager.class.getResource("/sounds/" + key + ".wav");
    }

    /**
     * Plays a sound effect once.
     *
     * @param key file name without .wav
     */
    public static void play(String key) {
        new AudioClip(find(key).toExternalForm()).play();   // โหลดแล้วเล่นเลย
    }

    /**
     * Loops a music track; does nothing if it is already playing.
     *
     * @param key file name without .wav
     */
    public static void playMusic(String key) {
        if (key.equals(musicKey)) {
            return;                       // เพลงนี้เล่นอยู่แล้ว ไม่เริ่มใหม่
        }
        if (music != null) {
            music.stop();                 // หยุดเพลงเก่าก่อน
        }
        music = new MediaPlayer(new Media(find(key).toExternalForm()));
        music.setCycleCount(MediaPlayer.INDEFINITE);   // วนไม่จบ
        music.setVolume(MUSIC_VOLUME);            // ดัง 25%
        music.play();
        musicKey = key;                   // จำไว้ว่าเล่นเพลงอะไร
    }
}
