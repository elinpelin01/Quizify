package Model;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.Random;

import static java.lang.Math.random;

public class Question {
    int timestampInt;
    String timestampString;
    String song;
    String artist;
    String lyric;
    String rightLyric;
    LrcLib lrc;
    int duration;


    //TODO: later check att timestamp inte kommer i slutet av låten.
    public Question(int duration, String song, String artist, LrcLib lrc){

        Random random = new Random();

        this.song = song;
        this.artist = artist;
        this.lrc = lrc;

        lyric = lrc.getSong(song, artist);


        timestampInt = random.nextInt(5, duration);
        System.out.println("timestamp: " + timestampInt);

       // System.out.println(lrc.getSyncedLyric());


        getALine(timestampInt);

        //System.out.println("lyruics: " + lyric);
        String[] wrongAnswers = new String[3];

    }


    //syncedLyric ser ut så här: [02:32.88]
    private String getTimestampString(){

        return timestampString;


    }

    private String getALine(int timestamp){
        LinkedList<String> lyric = lrc.getSyncedLyric();
        boolean found = false;


        while (!found){
            lyric.subList(0,9);

            System.out.println(lyric.subList(0,9));
            found = true;
        }

        for (String line:lyric) {
            if (line.substring(0,9) == timestampString){
                rightLyric = line;

            }
        }

        return "hej";
        ////////////////////////////////////////////////////////////////////////////7

        
    }


}
