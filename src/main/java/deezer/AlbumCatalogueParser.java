package deezer;

import deezer.model.*;

import java.math.BigDecimal;
import java.util.*;

public class AlbumCatalogueParser {

    public static AlbumCatalogue parseCatalogue(String manifestFileText) {
        List<String> lines = manifestFileText.lines().toList();

        Map<AlbumHeader, Artists> artistsPerAlbum = new HashMap<>();
        Map<AlbumHeader, List<Track>> tracksPerAlbum = new HashMap<>();
        List<Ad> ads = new ArrayList<>();

        AlbumHeader currentAlbumHeader = null;

        for (String line : lines) {
            Scanner lineScanner = new Scanner(line);
            ManifestRecordType type = ManifestRecordType.valueOf(lineScanner.next());
            String lineRemainder = line.replace(type.name(), "").trim();

            switch (type) {
                case ALBUMS, ADS -> {
                    // skip
                }
                case ALBUM -> currentAlbumHeader = parseAlbumHeader(lineRemainder);
                case TRACK -> {
                    Track currentTrack = parseTrack(lineRemainder);
                    // Assume that the currentAlbumHeader is initialized (this will always be true
                    // if the input manifest file is correct).
                    tracksPerAlbum.computeIfAbsent(currentAlbumHeader, k -> new ArrayList<>())
                            .add(currentTrack);
                }
                case ARTISTS -> {
                    Artists artists = parseArtists(lineRemainder);
                    // Here we assume there will only be a single artist list per album. If there
                    // are multiple, the last list will be taken as here we always override
                    artistsPerAlbum.put(currentAlbumHeader, artists);
                }
                case AD -> ads.add(parseAdd(lineRemainder));
            }
        }

        return assembleCatalogue(artistsPerAlbum, tracksPerAlbum, ads);
    }

    private static AlbumCatalogue assembleCatalogue(
            Map<AlbumHeader, Artists> artistsPerAlbum,
            Map<AlbumHeader, List<Track>> tracksPerAlbum,
            List<Ad> ads
    ) {
        assert artistsPerAlbum.keySet().containsAll(tracksPerAlbum.keySet()) :
                "The input is ill-formed.";

        List<Album> albums = tracksPerAlbum.keySet().stream().map(albumHeader -> Album.of(
                albumHeader,
                artistsPerAlbum.get(albumHeader),
                tracksPerAlbum.get(albumHeader)
        )).toList();

        return new AlbumCatalogue(albums, ads);
    }

    private static Ad parseAdd(String line) {
        String[] parts = line.split("; ");
        String advertiserName = parts[0];
        String length = parts[1];
        String[] priceAndCurrency = (parts[2]).trim().split(" ");
        return new Ad(advertiserName, length, new BigDecimal(priceAndCurrency[0]));
    }

    private static Artists parseArtists(String line) {
        return new Artists(Arrays.stream(line.split("; ")).toList());
    }

    private static Track parseTrack(String line) {
        String[] parts = line.split("; ");
        int trackNumber = Integer.parseInt(parts[0]);
        String name = parts[1];
        String length = parts[2];
        return new Track(trackNumber, name, length);
    }

    private static AlbumHeader parseAlbumHeader(String line) {
        String[] parts = line.split("; ");
        String leadArtist = parts[0];
        String name = parts[1];
        int year = Integer.parseInt(parts[2]);
        return new AlbumHeader(leadArtist, name, year);
    }

    private enum ManifestRecordType {
        ALBUMS,
        ALBUM,
        TRACK,
        ARTISTS,
        ADS,
        AD,
    }
}
