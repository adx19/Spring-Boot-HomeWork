package org.example.musicPlayer;

import org.springframework.stereotype.Component;

@Component
public class MediaLibrary {
    public void play(){
        System.out.println("Now playing: Your favorite song \uD83C\uDFB5");
    }
}
