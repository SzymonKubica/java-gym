package deezer.model;

import java.util.List;

public record Album(String leadArtist, String name, int year, List<String> artists,
                    List<Track> tracks) {
    public static Album of(AlbumHeader albumHeader, Artists artists, List<Track> tracks) {
        return new Album(
                albumHeader.leadArtist(),
                albumHeader.name(),
                albumHeader.year(),
                artists.artistNames(),
                tracks
        );
    }
}
