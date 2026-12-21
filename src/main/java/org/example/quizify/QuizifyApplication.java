package org.example.quizify;

import Model.LrcLib;
import Model.Spotify;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.io.IOException;

@SpringBootApplication(scanBasePackages = {"org.example.quizify", "Model"})
public class QuizifyApplication {

    public static void main(String[] args) {

        LrcLib lrc = new LrcLib();
        String output = lrc.getSong("true friends");
        //String output = lrc.getSong("hold+my+hand+(han)", "stray+kids");
        //System.out.println(output);

        ConfigurableApplicationContext ctx = SpringApplication.run(QuizifyApplication.class, args);

        Spotify spotify = ctx.getBean(Spotify.class);
        spotify.playSong("Dynamite", "BTS");


    }

}
