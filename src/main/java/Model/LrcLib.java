package Model;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Value;


public class LrcLib {

    @Value("${LRCLIB_SECRET}")
    private String secret;

    //TODO: göra en overloading på getSong
    //TODO: artist, låt, artist+låt?, album?
    public String getSong(String input) throws IOException, InterruptedException {

       // input = "pocketful+of+sunshine";
//        String query = "?breed=husky";

        URI uri = URI.create("https://lrclib.net/api/search?q="+input);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse response = HttpClient.newHttpClient().send(
                request, HttpResponse.BodyHandlers.ofString()
        );

        System.out.println(response.body());

//        String data = response.body();
        LrcLib[] text = new Gson().fromJson(response.body().toString(), LrcLib[].class);

        return "TEST";
    }

}
