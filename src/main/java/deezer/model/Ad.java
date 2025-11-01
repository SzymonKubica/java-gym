package deezer.model;

import java.math.BigDecimal;

/**
 * Models an advertisement that can be played between Deezer tracks.
 *
 * @param advertiser Name of the company being advertised.
 * @param length     Length of the track in the (minutes:seconds) format
 * @param price      Price of the add that Deezer charged the advertiser.
 */
public record Ad(String advertiser, String length, BigDecimal price) {
}
