package sound;

import java.applet.Applet;
import java.applet.AudioClip;

public class SoundImpl implements Sound {

    //public static final Sound attack = new Sound("/sound/breed.wav");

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
