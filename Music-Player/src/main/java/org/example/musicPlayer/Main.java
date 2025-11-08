package org.example.musicPlayer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main implements CommandLineRunner {
    @Autowired
    private MusicPlayer musicPlayer;
    public static void main(String[] args) {

        SpringApplication.run(Main.class, args);


    }

    @Override
    public void run(String[] args) throws Exception{
        musicPlayer.start();
    }
}