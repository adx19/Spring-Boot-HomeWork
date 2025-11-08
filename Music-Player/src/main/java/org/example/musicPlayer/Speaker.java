package org.example.musicPlayer;

import org.springframework.stereotype.Component;

@Component
public class Speaker {
    public void connect(){
        System.out.println("Speaker Connected");
    }
}
