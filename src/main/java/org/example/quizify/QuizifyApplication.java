package org.example.quizify;

import Model.LrcLib;
import Model.Question;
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


        /**
         * NEDAN KOD SKALL EJ TAS BORT; är bortkommenterad så Elin inte börjar spela Never gonna give you up på julmiddagen
         * För att testa, ta bort kommentaren och kör rad 30.
         * Glöm ej att kommentera rad 30 innan push!
         */
        Spotify spotify = ctx.getBean(Spotify.class);
        //spotify.playSong("Dynamite", "Bt");



        Question question = new Question(123232, "Never gonna give you up", "Rick Astley", lrc);
        question.makeNextLineQuestion();

    }

}
