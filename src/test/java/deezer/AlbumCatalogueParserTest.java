package deezer;

import deezer.model.AlbumCatalogue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlbumCatalogueParserTest {

    @Test
    void testSampleInputParsing() {
        String sampleInput = """
                ALBUMS
                ALBUM U2; Songs of Innocence; 2014
                ARTISTS Larry Mullen Jr.; The Edge; Bono; Adam Clayton
                TRACK 1; The Miracle; 4:15
                TRACK 2; Every Breaking Wave; 4:12
                TRACK 3; California; 4:00
                TRACK 4; Song for Someone; 3:47
                ALBUM Billie Eilish; When We All Fall Asleep Where Do We Go?; 2018
                ARTISTS Billie Eilish; Finneas O'Connell
                TRACK 1; Bad Guy; 3:14
                TRACK 2; When the Party's Over; 3:16
                ADS
                AD ING Bank; 0:20; 0.05 euros
                AD Bol.com; 0:15; 0.10 euros
                AD Albert Heijn; 0:30; 0.20 euros
                AD Specsavers; 0:15; 0.05 euros
                AD Kruidvat; 0:10; 0.07 euros
                """;

        AlbumCatalogue result = AlbumCatalogueParser.parseCatalogue(sampleInput);

        System.out.println(result);

        result.albums().forEach(System.out::println);
        result.ads().forEach(System.out::println);



    }

}