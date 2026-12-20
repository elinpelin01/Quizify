package Model;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Value;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Base64;

public class Spotify {

    @Value("${SPOTIFY_CLIENT_SECRET}")
    private String clientSecret;

    @Value("${SPOTIFY_CLIENT_ID}")
    private String clientId;

    // TODO:
    //  fixa user-credentials för att kunna spela låtar från spotify
    //  fixa så att det går att köra playSong-metoden

    public void playSong(String song, String artist) {

//        try {
//            // försöka spela låten här
//        } catch () {
//            // finns risk för evig loop
//            renewToken();
//            playSong(song, artist);
//        }

    }

    // Förhoppningsvis en metod som kan förnya Spotify-token automatiskt - används om token har gått ut när calls till Spotify görs
    private String renewToken() {

        String token = "";

        try {
            String clientInfo = clientId + ":" + clientSecret;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://accounts.spotify.com/api/token"))
                    .header("Authorization", "Basic " + Base64.getEncoder().encodeToString(clientInfo.getBytes()))
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .POST(HttpRequest.BodyPublishers.ofString(
                            "grant_type=client_credentials"
                    ))
                    .build();

            HttpResponse<String> response = HttpClient.newHttpClient().send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() != 200) {
                throw new RuntimeException("Failed when trying to renew Spotify-token : " + response.body());
            }

            JsonObject json = new Gson().fromJson(response.body(), JsonObject.class);

            token = json.get("access_token").getAsString();

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        return token;
    }

}


