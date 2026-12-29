package Model;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.hibernate.tool.schema.internal.exec.ScriptTargetOutputToFile;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Component
public class Spotify {

    @Value("${SPOTIFY_CLIENT_SECRET}")
    private String clientSecret;

    @Value("${SPOTIFY_CLIENT_ID}")
    private String clientId;

    @Value("${SPOTIFY_REFRESH_TOKEN}")
    private String refreshToken;

    private String accessToken = "";

    // TODO:
    //  fixa user-credentials för att kunna spela låtar från spotify
    //  fixa så att det går att köra playSong-metoden

    public void playSong(String song, String artist) {
        playSong(song, artist, true);

    }
    public void playSong(String song, String artist, boolean retry) {

        try {
            if (accessToken.isEmpty()) {
                accessToken = renewToken();
            }

            String query = URLEncoder.encode("track:" + song + " artist:" + artist, StandardCharsets.UTF_8);

            HttpRequest searchRequest = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.spotify.com/v1/search?type=track&limit=1&q="+query))
                    .header("Authorization", "Bearer " + accessToken)
                    .GET()
                    .build();


            HttpResponse<String> searchResponse = HttpClient.newHttpClient().send(
                    searchRequest,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (searchResponse.statusCode() == 401 && retry) {
                accessToken = renewToken();
                playSong(song, artist, false);
                return;
            }


            JsonArray items = new Gson().fromJson(searchResponse.body(), JsonObject.class)
                    .getAsJsonObject("tracks")
                    .getAsJsonArray("items");

            if (items.isEmpty()){
                //RICKROLL
                playSong("Never gonna give you up", "Rick Astley");
                return;
            }
            String trackUri = items.get(0).getAsJsonObject().get("uri").getAsString();


            HttpRequest playRequest = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.spotify.com/v1/me/player/play"))
                    .header("Authorization", "Bearer " + accessToken)
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString("{\"uris\":[\"" + trackUri + "\"]}"))
                    .build();

            HttpResponse<String> playResponse = HttpClient.newHttpClient().send(
                    playRequest,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (playResponse.statusCode() == 400){
                throw new RuntimeException("nbr 400 så länge");
            }

            if (playResponse.statusCode() == 401 && retry) {
                accessToken = renewToken();
                playSong(song, artist, false);
                return;
            }

            if (playResponse.statusCode() == 404) {
                throw new RuntimeException("Ingen aktiv Spotify enhet!");
            }

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public String getAccessToken(){
        if (accessToken.isEmpty()) {
            accessToken = renewToken();
        }
        return accessToken;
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
                            "grant_type=refresh_token&refresh_token=" + refreshToken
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


