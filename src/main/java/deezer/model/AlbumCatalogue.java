package deezer.model;

import java.util.List;

public record AlbumCatalogue(List<Album> albums, List<Ad> ads) {
}
