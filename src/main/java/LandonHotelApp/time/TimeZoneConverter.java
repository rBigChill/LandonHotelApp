package LandonHotelApp.time;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/**
 * Utility for converting times between ET, MT, and UTC.
 */
public final class TimeZoneConverter {

    private static final ZoneId ET = ZoneId.of("America/New_York");
    private static final ZoneId MT = ZoneId.of("America/Denver");
    private static final ZoneId UTC = ZoneId.of("UTC");

    private TimeZoneConverter() {}

    /**
     * Converts a local date-time from a source zone to a target zone.
     * @param localDateTime the local date-time in the source zone
     * @param from the source ZoneId
     * @param to the target ZoneId
     * @return ZonedDateTime in the target zone, same instant in time
     */
    public static ZonedDateTime convert(LocalDateTime localDateTime, ZoneId from, ZoneId to) {
        ZonedDateTime source = localDateTime.atZone(from);
        return source.withZoneSameInstant(to);
    }

    public static ZoneId et() { return ET; }
    public static ZoneId mt() { return MT; }
    public static ZoneId utc() { return UTC; }
}

