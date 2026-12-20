package org.example.quizify;

import Model.LrcLib;
import Model.Spotify;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;

@SpringBootApplication
public class QuizifyApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuizifyApplication.class, args);

//        LrcLib lrc = new LrcLib();
//        String output = lrc.getSong("pocketful+of+sunshine");
//        String output = lrc.getSong("hold+my+hand+(han)", "stray+kids");
//        System.out.println(output);

        Spotify spotify = new Spotify();
        spotify.playSong("dynamite", "bts");

    }

}
