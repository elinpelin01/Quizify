package Model;

import java.sql.SQLOutput;
import java.util.LinkedList;
import java.util.Random;


public class Question {
    int timestampInt;
    String timestampString;
    String song;
    String artist;
    String lyric;
    String rightLyric;
    String[] wrongLyrics;
    String question;
    Random random;

    String [] answers;

    String errorMsg = " NO LYRIC FOUND";

    LrcLib lrc;
    int duration;

    public int createTimestampInt() {

        if (duration >= 150){ // 150 = 2,5 min
            timestampInt = random.nextInt(5, 150);
        } else {
            timestampInt = random.nextInt(5, duration);
        }
        return timestampInt;
    }


    //TODO: later check att timestamp inte kommer i slutet av låten.
    public Question(int duration, String song, String artist, LrcLib lrc){

        random = new Random();

        this.song = song;
        this.artist = artist;
        this.lrc = lrc;
        this.duration = duration;

        lyric = lrc.getSong(song, artist);


//        if (duration >= 150){ // 150 = 2,5 min
//            timestampInt = random.nextInt(5, 150);
//        } else {
//            timestampInt = random.nextInt(5, duration);
//        }
        timestampInt = createTimestampInt();

        System.out.println("Timestamp: " + timestampInt);

        //System.out.println(lrc.getSyncedLyric());


//        rightLyric = getALine(timestampInt);
        rightLyric = getLyric();

        //System.out.println("lyruics: " + lyric);
        String[] wrongAnswers = new String[3];

    }


    //syncedLyric ser ut så här: [02:32.88]
    private String getTimestampString(){

        return timestampString;

    }

    private String getALine(int timestamp){

        LinkedList<String> lyric = lrc.getSyncedLyric();

        String timestampMin = String.valueOf(timestamp / 60);
        long tempTimestamp = (Integer.parseInt(timestampMin) * 60);
        tempTimestamp = timestamp - tempTimestamp;
        String timestampSec = String.valueOf(tempTimestamp);

        //System.out.println("Total timestamp: " + timestamp + "\nMin: " + timestampMin + "\nSec: "+timestampSec);

        if (Integer.parseInt(timestampMin) < 10) {
            timestampMin = "0"+timestampMin;
        }
        else if (Integer.parseInt(timestampMin) == 0) {
            timestampMin = "00";
        }
        if (Integer.parseInt(timestampSec) < 10) {
            timestampSec = "0"+timestampSec;
        }
        else if (Integer.parseInt(timestampSec) == 0) {
            timestampSec = "00";
        }

        timestampString = timestampMin+":"+timestampSec;

        boolean lrcFound = false;
        int index = 0;

        while ((index < lyric.size()) && !lrcFound) {

            if (timestampString.equals(lyric.get(index).substring(0, 5))){
                //System.out.println("FOUND "+lyric.get(index)+" AT "+timestampString);
                lrcFound = true;
                return lyric.get(index).substring(9);
            }
            index++;
            timestampInt = Integer.parseInt(timestampSec)+1;
            timestampString = timestampMin+":"+timestampInt;
        }

        if (!lrcFound) {
            getALine(timestampInt);
        }


        return errorMsg;
    }

    //returnar en array, array[0] är frågan, [1] är rätt svar, [2-4] är fel svar.
    private String[] makeIntroQuestion(){

        return new String[]{"hey", "hey"};
    }

    //returnar en array, array[0] är frågan, [1] är rätt svar, [2-4] är fel svar.
    public String[] makeNextLineQuestion(){

        //rightLyric
        answers = new String[5];

        answers[0] = "QuestionHERE";
        answers[1] = rightLyric;
        //todo: lägg till från array wornganswers[].

        System.out.println("RÄTT LYRIC" + rightLyric);

        for (int i = 2; i < answers.length; i++){

            do {
                answers[i] = getLyric();
            } while (answers[i].equals(answers[i - 1]));

            System.out.println("HEJ I NEXTLINE: " + answers[i]);
        }

        return answers;

    }

    public String getLyric(){
        String tempAnswer = getALine(createTimestampInt());

        while (tempAnswer.equals(rightLyric) || tempAnswer.equals(errorMsg)){
            tempAnswer = getALine(createTimestampInt());
        }

        return tempAnswer;
    }

    
    public String [] getAnswers(){
        return answers;
    }
}
