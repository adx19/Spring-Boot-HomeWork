package org.example.musicPlayer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MusicPlayer {
    @Autowired
    private Speaker speaker;
    @Autowired
    private Amplifier amplifier;
    @Autowired
    private MediaLibrary mediaLibrary;

    public void start(){

        speaker.connect();
        amplifier.power();
        mediaLibrary.play();
    }
}
