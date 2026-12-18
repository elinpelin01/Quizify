package org.example.quizify;

import Model.LrcLib;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;

@SpringBootApplication
public class QuizifyApplication {

    public static void main(String[] args) throws IOException, InterruptedException {
        SpringApplication.run(QuizifyApplication.class, args);
        LrcLib lrc = new LrcLib();
        String output = lrc.getSong("pocketful+of+sunshine");
        System.out.println(output);
    }

}
