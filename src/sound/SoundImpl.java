package sound;

import java.applet.Applet;
import java.applet.AudioClip;

public class SoundImpl implements Sound {

    public static final Sound background = new SoundImpl("/sound/sfondo.wav");
    public static final Sound dead = new SoundImpl("/sound/mortezombi.wav");
    public static final Sound damagezombi = new SoundImpl("/sound/dannoazombi.wav");
    public static final Sound punch = new SoundImpl("/sound/punch.wav");
    public static final Sound potion = new SoundImpl("/sound/potion.wav");
    public static final Sound shot = new SoundImpl("/sound/shot.wav");
    public static final Sound Kamehameha = new SoundImpl("/sound/Kamehameha.wav");
    public static final Sound levelup = new SoundImpl("/sound/levelup.wav");
    public static final Sound heart = new SoundImpl("/sound/heart.wav");

    private AudioClip sound;

    private SoundImpl(final String name) {
        sound = Applet.newAudioClip(SoundImpl.class.getResource(name));
    }

    public void play(final boolean loop) {
        if (loop) {
            sound.loop();
        } else {
            sound.play();
        }
    }

    public void stop() {
        sound.stop();
    }

}