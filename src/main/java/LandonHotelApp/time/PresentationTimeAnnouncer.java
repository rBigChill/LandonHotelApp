package LandonHotelApp.time;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Uses TimeZoneConverter to display a presentation time in ET, MT, and UTC.
 */
public final class PresentationTimeAnnouncer {

    private static final DateTimeFormatter HM = DateTimeFormatter.ofPattern("HH:mm");

    private PresentationTimeAnnouncer() {}

    /**
     * Prints the presentation time (assumed scheduled at the Landon Hotel in ET)
     * across ET, MT, and UTC zones in hours and minutes.
     *
     * @param presentationTimeET the local date-time of the presentation in ET
     */
    public static void printForET(LocalDateTime presentationTimeET) {
        ZoneId et = TimeZoneConverter.et();
        ZoneId mt = TimeZoneConverter.mt();
        ZoneId utc = TimeZoneConverter.utc();

        ZonedDateTime etTime = presentationTimeET.atZone(et);
        ZonedDateTime mtTime = etTime.withZoneSameInstant(mt);
        ZonedDateTime utcTime = etTime.withZoneSameInstant(utc);

        String message = String.format(
                "Online live presentation (Landon Hotel): %s ET | %s MT | %s UTC",
                etTime.format(HM), mtTime.format(HM), utcTime.format(HM));
        System.out.println(message);
    }

    /**
     * Convenience method: announce for today at a fixed ET time (e.g., 15:00 ET).
     */
    public static void printForTodayAt15ET() {
        LocalDate todayET = LocalDate.now(TimeZoneConverter.et());
        LocalDateTime at1500 = todayET.atTime(15, 0);
        printForET(at1500);
    }
}

