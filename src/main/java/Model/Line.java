package Model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Line {

    // Vet ej om allt behöver finnas kvar, men lämnar det så länge

    private String trackName;
    private String artistName;
    private String albumName;
    @JsonProperty("plainLyrics")
    private String plainLyrics;
    private String syncedLyrics;

    public String getPlainLyrics() {
        return plainLyrics;
    }

    public String getTrackName() {
        return trackName;
    }

    public String getArtistName() {
        return artistName;
    }

    public String getAlbumName() {
        return albumName;
    }

}
