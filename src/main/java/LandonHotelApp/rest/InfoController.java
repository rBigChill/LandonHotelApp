package LandonHotelApp.rest;

import LandonHotelApp.time.TimeZoneConverter;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;

@RestController
@RequestMapping(path = "/api/info", produces = MediaType.APPLICATION_JSON_VALUE)
@CrossOrigin
public class InfoController {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("MMM d, uuuu");
    private static final DateTimeFormatter TIME_FMT_12 = DateTimeFormatter.ofPattern("h:mm a");

    @GetMapping("/welcome")
    public Map<String, Object> welcome() {
        ResourceBundle en = ResourceBundle.getBundle("messages", Locale.ENGLISH);
        ResourceBundle fr = ResourceBundle.getBundle("messages", Locale.FRENCH);
        String enMsg = en.getString("welcome.message");
        String frMsg = fr.getString("welcome.message");
        Map<String, Object> resp = new HashMap<>();
        resp.put("english", enMsg);
        resp.put("french", frMsg);
        return resp;
    }

    @GetMapping("/presentation")
    public Map<String, Object> presentation() {
        ZoneId et = TimeZoneConverter.et();
        ZoneId mt = TimeZoneConverter.mt();
        ZoneId utc = TimeZoneConverter.utc();

        // Choose a reasonable default: today at 12:30 PM ET.
        LocalDate todayET = LocalDate.now(et);
        LocalDateTime at1230 = todayET.atTime(12, 30);

        ZonedDateTime etTime = at1230.atZone(et);
        ZonedDateTime mtTime = etTime.withZoneSameInstant(mt);
        ZonedDateTime utcTime = etTime.withZoneSameInstant(utc);

        String dateStr = etTime.format(DATE_FMT);
        String etStr = etTime.format(TIME_FMT_12) + " ET";
        String mtStr = mtTime.format(TIME_FMT_12) + " MT";
        String utcStr = utcTime.format(TIME_FMT_12) + " UTC";

        String line = String.format(
                "Join us for an online live presentation held at the Landon Hotel on %s at %s | %s | %s",
                dateStr, etStr, mtStr, utcStr);

        Map<String, Object> out = new HashMap<>();
        out.put("date", dateStr);
        out.put("et", etStr);
        out.put("mt", mtStr);
        out.put("utc", utcStr);
        out.put("message", line);
        return out;
    }
}

