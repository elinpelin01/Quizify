package Model;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;
import java.util.LinkedList;

import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class LrcLib {

    @Value("${LRCLIB_SECRET}")
    private String secret;

    private Line[] song;

    //TODO: artist, album (behövs det - isf hur gör vi med overloadning här?)
    //TODO: metod som tar input ex. "Pocketful of sunshine" --> "pocketful+of+sunshine"?

    // Hämtar låten vi skickar in (en overload-metod)
    public String getSong(String inputSong) {

        String output = changeStringToSendIt(inputSong);

        try {

            URI uri = URI.create("https://lrclib.net/api/search?q="+output);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse response = HttpClient.newHttpClient().send(
                    request, HttpResponse.BodyHandlers.ofString()
            );

            output = lyricPurifier(response);

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        return output;
    }

    // Hämtar låten från artisten som vi skickar med som parametrar (en overload-metod)
    public String getSong(String inputSong, String inputArtist) {
        String outputSong = changeStringToSendIt(inputSong);
        String outputArtist = changeStringToSendIt(inputArtist);
        String output = "";

        try {

            URI uri = URI.create("https://lrclib.net/api/search?track_name="+outputSong+"&artist_name="+outputArtist);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse response = HttpClient.newHttpClient().send(
                    request, HttpResponse.BodyHandlers.ofString()
            );

            output = lyricPurifier(response);

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        return output;
    }

    // Tar endast plainLyric från JSON och tar bort allt utom texten (dvs \n, mm)
    private String lyricPurifier(HttpResponse input) {

        song = new Gson().fromJson(input.body().toString(), Line[].class);
        StringBuilder stringBuilder = new StringBuilder();

        for (Line line : song) {
            stringBuilder.append(line.getPlainLyrics());
        }

        return stringBuilder.toString();
    }


    //tar bort blankspace och lägger till + så vi kan göra sökning.
    private String changeStringToSendIt(String inputString) {

        String newString = inputString.replace("\s", "+");

        return newString;
    }

    public LinkedList<String> getSyncedLyric(){

        LinkedList<String> linkedSong = new LinkedList<String>();

        String lyric = song[0].getSyncedLyrics();

        String splitOn = ", \\[";
        linkedSong.addAll(Arrays.asList(lyric.split(splitOn)));

        return linkedSong;

    }

}
