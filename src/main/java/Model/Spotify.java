package Model;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.hibernate.tool.schema.internal.exec.ScriptTargetOutputToFile;
import org.springframework.beans.factory.annotation.Value;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Base64;

public class Spotify {


// TODO check these 3 values are actually taken from .env
    @Value("${SPOTIFY_CLIENT_SECRET}")
    private String clientSecret;

    @Value("${SPOTIFY_CLIENT_ID}")
    private String clientId;

    @Value("${SPOTIFY_REFRESH_TOKEN}")
    private String refreshToken;

    private String token;

    // TODO:
    //  fixa user-credentials för att kunna spela låtar från spotify
    //  fixa så att det går att köra playSong-metoden

    public void playSong(String song, String artist) {
        playSong(song, artist,0);

    }
    public void playSong(String song, String artist, int nbrTries) {

//        try {
//            // försöka spela låten här
//        } catch () {
//            // finns risk för evig loop
//            renewToken();
//            playSong(song, artist);
//        }

        try {
            String clientInfo = clientId + ":" + clientSecret;
            renewToken();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.spotify.com/v1/me/player/play?"+clientId))
                    .header("Authorization", "Bearer " + Base64.getEncoder().encodeToString(this.token.getBytes())) //TODO check this token usage
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .PUT(HttpRequest.BodyPublishers.ofString(
                            "uris=[spotify:track:46Kcradxrva9Dny4lHU1b3]"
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

        } catch (IOException | InterruptedException e) {
            token = renewToken();
            nbrTries++;
            if (nbrTries < 2){
                playSong(song, artist, nbrTries);
                System.out.println("Testar 1 gång till");

            }

            throw new RuntimeException(e);
        }

    }

    // Förhoppningsvis en metod som kan förnya Spotify-token automatiskt - används om token har gått ut när calls till Spotify görs
    //it is not. sadge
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

            this.token = json.get("access_token").getAsString();

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }

        return token;
    }

}


