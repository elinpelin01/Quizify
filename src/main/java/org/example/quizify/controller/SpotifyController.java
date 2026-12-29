package org.example.quizify.controller;



import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import Model.Spotify;

@RestController
@RequestMapping("/api")
public class SpotifyController {

    private final Spotify spotify;

    public SpotifyController(Spotify spotify) {
        this.spotify = spotify;
    }

    @GetMapping("/token")
    public Map<String, String> getToken() {
            String accessToken = spotify.getAccessToken();
            return Map.of("accessToken", accessToken);
    }
}
